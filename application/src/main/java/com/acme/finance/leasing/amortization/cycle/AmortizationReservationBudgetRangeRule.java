package com.acme.finance.leasing.amortization.cycle;

import java.util.ArrayList;
import java.util.List;

public record AmortizationReservationBudgetRangeRule(double min, double max) implements AmortizationReservationRule {
    @Override
    public List<String> check(AmortizationReservation item) {
        double value = item.getBudget();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("budget %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("budget %s is above %s", value, max));
        }
        return problems;
    }
}
