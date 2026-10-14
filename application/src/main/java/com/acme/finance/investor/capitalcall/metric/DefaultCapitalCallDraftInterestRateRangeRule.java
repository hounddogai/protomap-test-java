package com.acme.finance.investor.capitalcall.metric;

import java.util.ArrayList;
import java.util.List;

public record DefaultCapitalCallDraftInterestRateRangeRule(
        double min,
        double max) implements DefaultCapitalCallDraftRule {
    @Override
    public List<String> check(DefaultCapitalCallDraft item) {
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
