package com.acme.finance.revrec.deferral.baseline;

import java.util.ArrayList;
import java.util.List;

public record RollingDeferralAuditScoreRangeRule(double min, double max) implements RollingDeferralAuditRule {
    @Override
    public List<String> check(RollingDeferralAudit item) {
        double value = item.getScore();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("score %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
