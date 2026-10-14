package com.acme.finance.investor.fund.agreement;

import java.util.ArrayList;
import java.util.List;

public record TieredFundDigestApprovalLimitRangeRule(double min, double max) implements TieredFundDigestRule {
    @Override
    public List<String> check(TieredFundDigest item) {
        double value = item.getApprovalLimit();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("approval limit %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("approval limit %s is above %s", value, max));
        }
        return problems;
    }
}
