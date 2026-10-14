package com.acme.finance.credit.limitbreach.group;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachAgreementRequiredCountryRule(String message) implements LimitBreachAgreementRule {
    @Override
    public List<String> check(LimitBreachAgreement item) {
        if ("".equals(item.getCountry().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
