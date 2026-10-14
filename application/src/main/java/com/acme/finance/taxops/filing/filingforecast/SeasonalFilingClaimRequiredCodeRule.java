package com.acme.finance.taxops.filing.filingforecast;

import java.util.ArrayList;
import java.util.List;

public record SeasonalFilingClaimRequiredCodeRule(String message) implements SeasonalFilingClaimRule {
    @Override
    public List<String> check(SeasonalFilingClaim item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
