package com.acme.finance.revrec.schedule.metric;

import java.util.ArrayList;
import java.util.List;

public record BatchedScheduleLedgerRequiredLabelRule(String message) implements BatchedScheduleLedgerRule {
    @Override
    public List<String> check(BatchedScheduleLedger item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
