package com.acme.finance.investor.distribution.policy;

import java.util.ArrayList;
import java.util.List;

public record DistributionAgreementLimitRangeRule(int min, int max) implements DistributionAgreementRule {
    @Override
    public List<String> check(DistributionAgreement item) {
        int value = item.getLimit();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("limit %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
