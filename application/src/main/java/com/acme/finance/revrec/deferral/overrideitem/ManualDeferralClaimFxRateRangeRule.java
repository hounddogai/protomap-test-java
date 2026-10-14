package com.acme.finance.revrec.deferral.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record ManualDeferralClaimFxRateRangeRule(double min, double max) implements ManualDeferralClaimRule {
    @Override
    public List<String> check(ManualDeferralClaim item) {
        double value = item.getFxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("fx rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
