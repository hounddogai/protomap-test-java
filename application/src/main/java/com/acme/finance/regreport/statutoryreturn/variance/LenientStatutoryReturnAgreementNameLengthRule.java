package com.acme.finance.regreport.statutoryreturn.variance;

import java.util.ArrayList;
import java.util.List;

public record LenientStatutoryReturnAgreementNameLengthRule(
        int maxLength) implements LenientStatutoryReturnAgreementRule {
    @Override
    public List<String> check(LenientStatutoryReturnAgreement item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
