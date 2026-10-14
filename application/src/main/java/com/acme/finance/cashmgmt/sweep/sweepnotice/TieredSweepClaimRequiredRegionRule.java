package com.acme.finance.cashmgmt.sweep.sweepnotice;

import java.util.ArrayList;
import java.util.List;

public record TieredSweepClaimRequiredRegionRule(String message) implements TieredSweepClaimRule {
    @Override
    public List<String> check(TieredSweepClaim item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
