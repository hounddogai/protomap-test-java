package com.acme.finance.investor.fund.claim;

import java.util.ArrayList;
import java.util.List;

public record FundClaimAmountRangeRule(double min, double max) implements FundClaimRule {
    @Override
    public List<String> check(FundClaim item) {
        double value = item.getAmount();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("amount %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("amount %s is above %s", value, max));
        }
        return problems;
    }
}
