package com.acme.finance.cashmgmt.sweep.proposal;

import java.util.ArrayList;
import java.util.List;

public record FallbackSweepLedgerVersionRangeRule(int min, int max) implements FallbackSweepLedgerRule {
    @Override
    public List<String> check(FallbackSweepLedger item) {
        int value = item.getVersion();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("version %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
