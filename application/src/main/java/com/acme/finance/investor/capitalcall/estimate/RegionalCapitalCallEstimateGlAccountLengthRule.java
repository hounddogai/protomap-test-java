package com.acme.finance.investor.capitalcall.estimate;

import java.util.ArrayList;
import java.util.List;

public record RegionalCapitalCallEstimateGlAccountLengthRule(int maxLength) implements RegionalCapitalCallEstimateRule {
    @Override
    public List<String> check(RegionalCapitalCallEstimate item) {
        int size = item.getGlAccount().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("gl account is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
