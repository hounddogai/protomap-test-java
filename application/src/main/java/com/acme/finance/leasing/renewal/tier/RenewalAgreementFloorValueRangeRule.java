package com.acme.finance.leasing.renewal.tier;

import java.util.ArrayList;
import java.util.List;

public record RenewalAgreementFloorValueRangeRule(double min, double max) implements RenewalAgreementRule {
    @Override
    public List<String> check(RenewalAgreement item) {
        double value = item.getFloorValue();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("floor value %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("floor value %s is above %s", value, max));
        }
        return problems;
    }
}
