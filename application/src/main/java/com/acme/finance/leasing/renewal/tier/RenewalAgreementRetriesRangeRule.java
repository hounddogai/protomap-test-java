package com.acme.finance.leasing.renewal.tier;

import java.util.ArrayList;
import java.util.List;

public record RenewalAgreementRetriesRangeRule(int min, int max) implements RenewalAgreementRule {
    @Override
    public List<String> check(RenewalAgreement item) {
        int value = item.getRetries();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("retries %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("retries %s is above %s", value, max));
        }
        return problems;
    }
}
