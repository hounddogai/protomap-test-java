package com.acme.finance.revrec.deferral.summary;

import java.util.ArrayList;
import java.util.List;

public record DeferralCheckpointRequiredCounterpartyRule(String message) implements DeferralCheckpointRule {
    @Override
    public List<String> check(DeferralCheckpoint item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
