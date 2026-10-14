package com.acme.finance.leasing.renewal.entry;

import java.util.ArrayList;
import java.util.List;

public record RenewalForecastArchivedGuardRule(int limit) implements RenewalForecastRule {
    @Override
    public List<String> check(RenewalForecast item) {
        if (item.isArchived() && item.getBatchSize() > limit) {
            return new ArrayList<>(List.of(
                    String.format("batch size %s exceeds %s while archived", item.getBatchSize(), limit)));
        }
        return new ArrayList<>();
    }
}
