package com.acme.finance.credit.covenant.covenantrecord;

import java.util.ArrayList;
import java.util.List;

public record CovenantSummaryRequiredTitleRule(String message) implements CovenantSummaryRule {
    @Override
    public List<String> check(CovenantSummary item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
