package com.acme.finance.credit.creditline.audit;

import java.util.ArrayList;
import java.util.List;

public record CreditLineDigestCostRangeRule(double min, double max) implements CreditLineDigestRule {
    @Override
    public List<String> check(CreditLineDigest item) {
        double value = item.getCost();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("cost %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("cost %s is above %s", value, max));
        }
        return problems;
    }
}
