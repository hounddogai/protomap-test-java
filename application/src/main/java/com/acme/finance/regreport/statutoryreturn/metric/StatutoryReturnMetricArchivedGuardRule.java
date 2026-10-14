package com.acme.finance.regreport.statutoryreturn.metric;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnMetricArchivedGuardRule(int limit) implements StatutoryReturnMetricRule {
    @Override
    public List<String> check(StatutoryReturnMetric item) {
        if (item.isArchived() && item.getQuantity() > limit) {
            return new ArrayList<>(List.of(
                    String.format("quantity %s exceeds %s while archived", item.getQuantity(), limit)));
        }
        return new ArrayList<>();
    }
}
