package com.acme.finance.revrec.deferral.baseline;

import java.util.ArrayList;
import java.util.List;

public record CappedDeferralCheckpointRequiredRegionRule(String message) implements CappedDeferralCheckpointRule {
    @Override
    public List<String> check(CappedDeferralCheckpoint item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
