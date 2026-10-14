package com.acme.finance.regreport.statutoryreturn.score;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnAgreementRequiredCodeRule(String message) implements StatutoryReturnAgreementRule {
    @Override
    public List<String> check(StatutoryReturnAgreement item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
