package com.acme.finance.spendctl.receipt.score;

import java.util.ArrayList;
import java.util.List;

public record ReceiptReservationRatioRangeRule(double min, double max) implements ReceiptReservationRule {
    @Override
    public List<String> check(ReceiptReservation item) {
        double value = item.getRatio();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ratio %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ratio %s is above %s", value, max));
        }
        return problems;
    }
}
