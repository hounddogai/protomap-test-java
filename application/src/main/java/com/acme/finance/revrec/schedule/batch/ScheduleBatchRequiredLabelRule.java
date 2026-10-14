package com.acme.finance.revrec.schedule.batch;

import java.util.ArrayList;
import java.util.List;

public record ScheduleBatchRequiredLabelRule(String message) implements ScheduleBatchRule {
    @Override
    public List<String> check(ScheduleBatch item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
