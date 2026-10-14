package com.acme.finance.regreport.statutoryreturn.score;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnAgreementCodeLengthRule(int maxLength) implements StatutoryReturnAgreementRule {
    @Override
    public List<String> check(StatutoryReturnAgreement item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
