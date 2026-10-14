package com.acme.finance.regreport.filing.ledger;

import java.util.ArrayList;
import java.util.List;

public record RegionalFilingEstimateCodeLengthRule(int maxLength) implements RegionalFilingEstimateRule {
    @Override
    public List<String> check(RegionalFilingEstimate item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
