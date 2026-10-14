package com.acme.finance.fpna.variance.template;

import java.util.ArrayList;
import java.util.List;

public record RegionalVarianceAgreementMinimumRangeRule(
        double min,
        double max) implements RegionalVarianceAgreementRule {
    @Override
    public List<String> check(RegionalVarianceAgreement item) {
        double value = item.getMinimum();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("minimum %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("minimum %s is above %s", value, max));
        }
        return problems;
    }
}
