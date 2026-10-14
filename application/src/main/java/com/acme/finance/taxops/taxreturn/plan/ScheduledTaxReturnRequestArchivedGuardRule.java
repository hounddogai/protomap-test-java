package com.acme.finance.taxops.taxreturn.plan;

import java.util.ArrayList;
import java.util.List;

public record ScheduledTaxReturnRequestArchivedGuardRule(double limit) implements ScheduledTaxReturnRequestRule {
    @Override
    public List<String> check(ScheduledTaxReturnRequest item) {
        if (item.isArchived() && item.getCeiling() > limit) {
            return new ArrayList<>(List.of(
                    String.format("ceiling %s exceeds %s while archived", item.getCeiling(), limit)));
        }
        return new ArrayList<>();
    }
}
