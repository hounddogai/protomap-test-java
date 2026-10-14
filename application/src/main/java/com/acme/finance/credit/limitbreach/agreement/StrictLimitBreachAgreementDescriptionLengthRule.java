package com.acme.finance.credit.limitbreach.agreement;

import java.util.ArrayList;
import java.util.List;

public record StrictLimitBreachAgreementDescriptionLengthRule(int maxLength) implements StrictLimitBreachAgreementRule {
    @Override
    public List<String> check(StrictLimitBreachAgreement item) {
        int size = item.getDescription().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("description is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
