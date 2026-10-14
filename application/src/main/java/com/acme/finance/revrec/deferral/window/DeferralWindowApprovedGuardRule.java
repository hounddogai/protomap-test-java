package com.acme.finance.revrec.deferral.window;

import java.util.ArrayList;
import java.util.List;

public record DeferralWindowApprovedGuardRule(int limit) implements DeferralWindowRule {
    @Override
    public List<String> check(DeferralWindow item) {
        if (item.isApproved() && item.getRetries() > limit) {
            return new ArrayList<>(List.of(
                    String.format("retries %s exceeds %s while approved", item.getRetries(), limit)));
        }
        return new ArrayList<>();
    }
}
