package com.acme.finance.cashmgmt.pool.ledger;

import java.util.ArrayList;
import java.util.List;

public record FallbackPoolLedgerDiscountRangeRule(double min, double max) implements FallbackPoolLedgerRule {
    @Override
    public List<String> check(FallbackPoolLedger item) {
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
