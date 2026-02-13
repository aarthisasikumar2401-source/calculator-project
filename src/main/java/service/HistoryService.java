package com.example.calculator.service;

import com.example.calculator.repository.HistoryRepository;
import com.example.calculator.model.History;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class HistoryService {

    private final HistoryRepository historyRepository;

    public HistoryService(HistoryRepository historyRepository) {
        this.historyRepository = historyRepository;
    }

    public History addHistory(String expression, String result) {
        History history = new History(expression, result);
        return historyRepository.save(history);
    }

    public List<History> getAllHistory() {
        return historyRepository.findAll();
    }

    public void deleteHistory(String id) {
        historyRepository.deleteById(id);
    }
}
