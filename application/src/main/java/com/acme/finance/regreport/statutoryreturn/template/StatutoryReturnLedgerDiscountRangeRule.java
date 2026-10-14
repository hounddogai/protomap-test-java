package com.acme.finance.regreport.statutoryreturn.template;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnLedgerDiscountRangeRule(double min, double max) implements StatutoryReturnLedgerRule {
    @Override
    public List<String> check(StatutoryReturnLedger item) {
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
