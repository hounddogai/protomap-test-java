package com.acme.finance.revrec.schedule.batch;

import java.util.ArrayList;
import java.util.List;

public record ScheduleBatchRequiredCodeRule(String message) implements ScheduleBatchRule {
    @Override
    public List<String> check(ScheduleBatch item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
