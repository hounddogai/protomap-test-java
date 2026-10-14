package com.acme.finance.taxops.nexus.bundle;

import java.util.ArrayList;
import java.util.List;

public record SeasonalNexusRequestApprovedGuardRule(double limit) implements SeasonalNexusRequestRule {
    @Override
    public List<String> check(SeasonalNexusRequest item) {
        if (item.isApproved() && item.getExposure() > limit) {
            return new ArrayList<>(List.of(
                    String.format("exposure %s exceeds %s while approved", item.getExposure(), limit)));
        }
        return new ArrayList<>();
    }
}
