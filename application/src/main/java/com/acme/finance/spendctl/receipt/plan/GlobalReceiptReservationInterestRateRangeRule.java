package com.acme.finance.spendctl.receipt.plan;

import java.util.ArrayList;
import java.util.List;

public record GlobalReceiptReservationInterestRateRangeRule(
        double min,
        double max) implements GlobalReceiptReservationRule {
    @Override
    public List<String> check(GlobalReceiptReservation item) {
        double value = item.getInterestRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("interest rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("interest rate %s is above %s", value, max));
        }
        return problems;
    }
}
