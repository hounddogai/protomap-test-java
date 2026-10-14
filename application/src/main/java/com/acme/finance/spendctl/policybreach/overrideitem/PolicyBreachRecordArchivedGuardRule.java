package com.acme.finance.spendctl.policybreach.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachRecordArchivedGuardRule(double limit) implements PolicyBreachRecordRule {
    @Override
    public List<String> check(PolicyBreachRecord item) {
        if (item.isArchived() && item.getCeiling() > limit) {
            return new ArrayList<>(List.of(
                    String.format("ceiling %s exceeds %s while archived", item.getCeiling(), limit)));
        }
        return new ArrayList<>();
    }
}
