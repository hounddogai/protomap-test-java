package com.acme.finance.closeops.elimination.notice;

import java.util.ArrayList;
import java.util.List;

public record EliminationForecastRequiredLedgerCodeRule(String message) implements EliminationForecastRule {
    @Override
    public List<String> check(EliminationForecast item) {
        if ("".equals(item.getLedgerCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
