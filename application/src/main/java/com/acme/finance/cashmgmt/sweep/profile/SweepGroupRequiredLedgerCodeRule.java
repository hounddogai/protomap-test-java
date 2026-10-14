package com.acme.finance.cashmgmt.sweep.profile;

import java.util.ArrayList;
import java.util.List;

public record SweepGroupRequiredLedgerCodeRule(String message) implements SweepGroupRule {
    @Override
    public List<String> check(SweepGroup item) {
        if ("".equals(item.getLedgerCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
