package com.acme.finance.fpna.allocation.agreement;

import java.util.ArrayList;
import java.util.List;

public record AllocationAgreementScoreRangeRule(double min, double max) implements AllocationAgreementRule {
    @Override
    public List<String> check(AllocationAgreement item) {
        double value = item.getScore();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("score %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("score %s is above %s", value, max));
        }
        return problems;
    }
}
