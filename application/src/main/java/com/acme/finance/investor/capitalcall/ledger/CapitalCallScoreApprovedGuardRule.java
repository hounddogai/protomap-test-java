package com.acme.finance.investor.capitalcall.ledger;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallScoreApprovedGuardRule(double limit) implements CapitalCallScoreRule {
    @Override
    public List<String> check(CapitalCallScore item) {
        if (item.isApproved() && item.getThreshold() > limit) {
            return new ArrayList<>(List.of(
                    String.format("threshold %s exceeds %s while approved", item.getThreshold(), limit)));
        }
        return new ArrayList<>();
    }
}
