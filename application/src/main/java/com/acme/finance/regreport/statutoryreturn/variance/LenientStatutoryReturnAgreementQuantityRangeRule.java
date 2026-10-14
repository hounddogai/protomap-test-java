package com.acme.finance.regreport.statutoryreturn.variance;

import java.util.ArrayList;
import java.util.List;

public record LenientStatutoryReturnAgreementQuantityRangeRule(
        int min,
        int max) implements LenientStatutoryReturnAgreementRule {
    @Override
    public List<String> check(LenientStatutoryReturnAgreement item) {
        int value = item.getQuantity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("quantity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
