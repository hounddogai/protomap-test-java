package com.acme.finance.investor.capitalcall.callestimate;

import java.util.ArrayList;
import java.util.List;

public record PendingCapitalCallEstimateSummaryLengthRule(int maxLength) implements PendingCapitalCallEstimateRule {
    @Override
    public List<String> check(PendingCapitalCallEstimate item) {
        int size = item.getSummary().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("summary is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
