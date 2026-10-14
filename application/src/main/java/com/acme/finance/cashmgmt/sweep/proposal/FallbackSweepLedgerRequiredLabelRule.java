package com.acme.finance.cashmgmt.sweep.proposal;

import java.util.ArrayList;
import java.util.List;

public record FallbackSweepLedgerRequiredLabelRule(String message) implements FallbackSweepLedgerRule {
    @Override
    public List<String> check(FallbackSweepLedger item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
