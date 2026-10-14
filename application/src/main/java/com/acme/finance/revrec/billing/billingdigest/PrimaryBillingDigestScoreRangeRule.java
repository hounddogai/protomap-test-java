package com.acme.finance.revrec.billing.billingdigest;

import java.util.ArrayList;
import java.util.List;

public record PrimaryBillingDigestScoreRangeRule(double min, double max) implements PrimaryBillingDigestRule {
    @Override
    public List<String> check(PrimaryBillingDigest item) {
        double value = item.getScore();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("score %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
