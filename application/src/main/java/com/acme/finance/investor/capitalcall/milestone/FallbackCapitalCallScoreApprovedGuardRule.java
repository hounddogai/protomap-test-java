package com.acme.finance.investor.capitalcall.milestone;

import java.util.ArrayList;
import java.util.List;

public record FallbackCapitalCallScoreApprovedGuardRule(double limit) implements FallbackCapitalCallScoreRule {
    @Override
    public List<String> check(FallbackCapitalCallScore item) {
        if (item.isApproved() && item.getScore() > limit) {
            return new ArrayList<>(List.of(
                    String.format("score %s exceeds %s while approved", item.getScore(), limit)));
        }
        return new ArrayList<>();
    }
}
