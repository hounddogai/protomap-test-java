package com.acme.finance.investor.capitalcall.callestimate;

import java.util.ArrayList;
import java.util.List;

public record PendingCapitalCallEstimateTitleLengthRule(int maxLength) implements PendingCapitalCallEstimateRule {
    @Override
    public List<String> check(PendingCapitalCallEstimate item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
