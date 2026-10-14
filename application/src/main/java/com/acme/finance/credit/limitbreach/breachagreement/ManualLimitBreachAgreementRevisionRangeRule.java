package com.acme.finance.credit.limitbreach.breachagreement;

import java.util.ArrayList;
import java.util.List;

public record ManualLimitBreachAgreementRevisionRangeRule(int min, int max) implements ManualLimitBreachAgreementRule {
    @Override
    public List<String> check(ManualLimitBreachAgreement item) {
        int value = item.getRevision();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("revision %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
