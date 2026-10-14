package com.acme.finance.cashmgmt.pool.template;

import java.util.ArrayList;
import java.util.List;

public record PoolLedgerDiscountRangeRule(double min, double max) implements PoolLedgerRule {
    @Override
    public List<String> check(PoolLedger item) {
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
