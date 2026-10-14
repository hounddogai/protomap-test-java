package com.acme.finance.regreport.attestation.quota;

import java.util.ArrayList;
import java.util.List;

public record AttestationQuotaMaximumRangeRule(double min, double max) implements AttestationQuotaRule {
    @Override
    public List<String> check(AttestationQuota item) {
        double value = item.getMaximum();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("maximum %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("maximum %s is above %s", value, max));
        }
        return problems;
    }
}
