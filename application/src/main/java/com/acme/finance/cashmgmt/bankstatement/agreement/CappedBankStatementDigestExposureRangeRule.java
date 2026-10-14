package com.acme.finance.cashmgmt.bankstatement.agreement;

import java.util.ArrayList;
import java.util.List;

public record CappedBankStatementDigestExposureRangeRule(
        double min,
        double max) implements CappedBankStatementDigestRule {
    @Override
    public List<String> check(CappedBankStatementDigest item) {
        double value = item.getExposure();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("exposure %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("exposure %s is above %s", value, max));
        }
        return problems;
    }
}
