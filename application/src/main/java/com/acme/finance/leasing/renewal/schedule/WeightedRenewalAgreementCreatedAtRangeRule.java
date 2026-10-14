package com.acme.finance.leasing.renewal.schedule;

import java.util.ArrayList;
import java.util.List;

public record WeightedRenewalAgreementCreatedAtRangeRule(int min, int max) implements WeightedRenewalAgreementRule {
    @Override
    public List<String> check(WeightedRenewalAgreement item) {
        int value = item.getCreatedAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("created at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("created at %s is above %s", value, max));
        }
        return problems;
    }
}
