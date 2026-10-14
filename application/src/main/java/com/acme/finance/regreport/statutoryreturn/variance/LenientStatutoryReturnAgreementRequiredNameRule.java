package com.acme.finance.regreport.statutoryreturn.variance;

import java.util.ArrayList;
import java.util.List;

public record LenientStatutoryReturnAgreementRequiredNameRule(
        String message) implements LenientStatutoryReturnAgreementRule {
    @Override
    public List<String> check(LenientStatutoryReturnAgreement item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
