package com.acme.finance.credit.limitbreach.batch;

import java.util.ArrayList;
import java.util.List;

public record RegionalLimitBreachAgreementTitleLengthRule(int maxLength) implements RegionalLimitBreachAgreementRule {
    @Override
    public List<String> check(RegionalLimitBreachAgreement item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
