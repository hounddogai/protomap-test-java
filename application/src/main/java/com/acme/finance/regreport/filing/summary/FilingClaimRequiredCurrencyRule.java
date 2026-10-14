package com.acme.finance.regreport.filing.summary;

import java.util.ArrayList;
import java.util.List;

public record FilingClaimRequiredCurrencyRule(String message) implements FilingClaimRule {
    @Override
    public List<String> check(FilingClaim item) {
        if ("".equals(item.getCurrency().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
