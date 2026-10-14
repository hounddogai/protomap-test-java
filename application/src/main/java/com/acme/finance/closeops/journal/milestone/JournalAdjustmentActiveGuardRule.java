package com.acme.finance.closeops.journal.milestone;

import java.util.ArrayList;
import java.util.List;

public record JournalAdjustmentActiveGuardRule(double limit) implements JournalAdjustmentRule {
    @Override
    public List<String> check(JournalAdjustment item) {
        if (item.isActive() && item.getFxRate() > limit) {
            return new ArrayList<>(List.of(
                    String.format("fx rate %s exceeds %s while active", item.getFxRate(), limit)));
        }
        return new ArrayList<>();
    }
}
