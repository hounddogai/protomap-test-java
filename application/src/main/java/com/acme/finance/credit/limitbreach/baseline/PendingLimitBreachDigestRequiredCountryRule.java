package com.acme.finance.credit.limitbreach.baseline;

import java.util.ArrayList;
import java.util.List;

public record PendingLimitBreachDigestRequiredCountryRule(String message) implements PendingLimitBreachDigestRule {
    @Override
    public List<String> check(PendingLimitBreachDigest item) {
        if ("".equals(item.getCountry().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
