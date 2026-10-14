package com.acme.finance.credit.limitbreach.breachagreement;

import java.util.ArrayList;
import java.util.List;

public record ManualLimitBreachAgreementLocaleLengthRule(int maxLength) implements ManualLimitBreachAgreementRule {
    @Override
    public List<String> check(ManualLimitBreachAgreement item) {
        int size = item.getLocale().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("locale is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
