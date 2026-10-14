package com.acme.finance.investor.capitalcall.manifest;

import java.util.ArrayList;
import java.util.List;

public record PendingCapitalCallDraftMaximumRangeRule(double min, double max) implements PendingCapitalCallDraftRule {
    @Override
    public List<String> check(PendingCapitalCallDraft item) {
        double value = item.getMaximum();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("maximum %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("maximum %s is above %s", value, max));
        }
        return problems;
    }
}
