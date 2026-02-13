package com.example.calculator.controller;

import com.example.calculator.model.History;
import com.example.calculator.service.HistoryService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/history")

public class HistoryController {

    private final HistoryService historyService;

    public HistoryController(HistoryService historyService) {
        this.historyService = historyService;
    }

    // ➕ Save history
    @PostMapping
    public History addHistory(@RequestBody History history) {
        return historyService.addHistory(
                history.getExpression(),
                history.getResult()
        );
    }

    @GetMapping
    public List<History> getAllHistory() {
        return historyService.getAllHistory();
    }


    @DeleteMapping("/{id}")
    public void deleteHistory(@PathVariable String id) {
        historyService.deleteHistory(id);
    }
}
