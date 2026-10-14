package com.acme.finance.credit.limitbreach.group;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachAgreementGlAccountLengthRule(int maxLength) implements LimitBreachAgreementRule {
    @Override
    public List<String> check(LimitBreachAgreement item) {
        int size = item.getGlAccount().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("gl account is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
