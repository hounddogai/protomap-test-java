package com.acme.finance.cashmgmt.bankstatement.milestone;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveBankStatementRecordDiscountRangeRule(
        double min,
        double max) implements AdaptiveBankStatementRecordRule {
    @Override
    public List<String> check(AdaptiveBankStatementRecord item) {
        double value = item.getDiscount();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("discount %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("discount %s is above %s", value, max));
        }
        return problems;
    }
}
