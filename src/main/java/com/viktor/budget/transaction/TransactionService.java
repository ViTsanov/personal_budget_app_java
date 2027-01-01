package com.viktor.budget.transaction;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TransactionService {

    private final List<Transaction> transactions = new ArrayList<>();

    public List<Transaction> getAll() {
        return transactions;
    }
}