package com.acme.finance.regreport.filing.ledger;

import java.util.ArrayList;
import java.util.List;

public record RegionalFilingEstimateEntityCodeLengthRule(int maxLength) implements RegionalFilingEstimateRule {
    @Override
    public List<String> check(RegionalFilingEstimate item) {
        int size = item.getEntityCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("entity code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
