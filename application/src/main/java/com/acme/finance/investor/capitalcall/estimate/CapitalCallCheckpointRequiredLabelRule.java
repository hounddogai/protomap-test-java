package com.acme.finance.investor.capitalcall.estimate;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallCheckpointRequiredLabelRule(String message) implements CapitalCallCheckpointRule {
    @Override
    public List<String> check(CapitalCallCheckpoint item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
