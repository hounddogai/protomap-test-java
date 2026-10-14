package com.acme.finance.revrec.deferral.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveDeferralCheckpointRequiredSourceRule(String message) implements AdaptiveDeferralCheckpointRule {
    @Override
    public List<String> check(AdaptiveDeferralCheckpoint item) {
        if ("".equals(item.getSource().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
