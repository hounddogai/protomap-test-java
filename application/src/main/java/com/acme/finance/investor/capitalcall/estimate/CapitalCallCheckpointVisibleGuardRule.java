package com.acme.finance.investor.capitalcall.estimate;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallCheckpointVisibleGuardRule(double limit) implements CapitalCallCheckpointRule {
    @Override
    public List<String> check(CapitalCallCheckpoint item) {
        if (item.isVisible() && item.getFxRate() > limit) {
            return new ArrayList<>(List.of(
                    String.format("fx rate %s exceeds %s while visible", item.getFxRate(), limit)));
        }
        return new ArrayList<>();
    }
}
