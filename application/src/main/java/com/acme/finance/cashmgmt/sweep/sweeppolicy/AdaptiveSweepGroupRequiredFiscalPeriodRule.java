package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveSweepGroupRequiredFiscalPeriodRule(String message) implements AdaptiveSweepGroupRule {
    @Override
    public List<String> check(AdaptiveSweepGroup item) {
        if ("".equals(item.getFiscalPeriod().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
