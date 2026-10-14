package com.acme.finance.investor.capitalcall.callestimate;

import java.util.ArrayList;
import java.util.List;

public record PendingCapitalCallEstimateCodeLengthRule(int maxLength) implements PendingCapitalCallEstimateRule {
    @Override
    public List<String> check(PendingCapitalCallEstimate item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
