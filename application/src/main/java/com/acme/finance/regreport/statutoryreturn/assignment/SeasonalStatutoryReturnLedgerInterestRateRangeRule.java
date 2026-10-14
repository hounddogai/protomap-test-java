package com.acme.finance.regreport.statutoryreturn.assignment;

import java.util.ArrayList;
import java.util.List;

public record SeasonalStatutoryReturnLedgerInterestRateRangeRule(
        double min,
        double max) implements SeasonalStatutoryReturnLedgerRule {
    @Override
    public List<String> check(SeasonalStatutoryReturnLedger item) {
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
