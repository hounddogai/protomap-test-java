package com.acme.finance.credit.limitbreach.agreement;

import java.util.ArrayList;
import java.util.List;

public record StrictLimitBreachAgreementVersionRangeRule(int min, int max) implements StrictLimitBreachAgreementRule {
    @Override
    public List<String> check(StrictLimitBreachAgreement item) {
        int value = item.getVersion();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("version %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
