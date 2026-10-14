package com.acme.finance.investor.capitalcall.primarycallestimate;

import java.util.ArrayList;
import java.util.List;

public record RollingCapitalCallEstimateRequiredNotesRule(String message) implements RollingCapitalCallEstimateRule {
    @Override
    public List<String> check(RollingCapitalCallEstimate item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
