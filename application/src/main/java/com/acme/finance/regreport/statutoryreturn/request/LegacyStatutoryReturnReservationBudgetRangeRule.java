package com.acme.finance.regreport.statutoryreturn.request;

import java.util.ArrayList;
import java.util.List;

public record LegacyStatutoryReturnReservationBudgetRangeRule(
        double min,
        double max) implements LegacyStatutoryReturnReservationRule {
    @Override
    public List<String> check(LegacyStatutoryReturnReservation item) {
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
