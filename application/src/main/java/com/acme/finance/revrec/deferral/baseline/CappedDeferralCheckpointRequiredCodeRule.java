package com.acme.finance.revrec.deferral.baseline;

import java.util.ArrayList;
import java.util.List;

public record CappedDeferralCheckpointRequiredCodeRule(String message) implements CappedDeferralCheckpointRule {
    @Override
    public List<String> check(CappedDeferralCheckpoint item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
