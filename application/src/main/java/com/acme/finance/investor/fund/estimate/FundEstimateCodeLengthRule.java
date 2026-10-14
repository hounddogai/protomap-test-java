package com.acme.finance.investor.fund.estimate;

import java.util.ArrayList;
import java.util.List;

public record FundEstimateCodeLengthRule(int maxLength) implements FundEstimateRule {
    @Override
    public List<String> check(FundEstimate item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
