package com.acme.finance.credit.limitbreach.batch;

import java.util.ArrayList;
import java.util.List;

public record RegionalLimitBreachAgreementRequiredCodeRule(String message) implements RegionalLimitBreachAgreementRule {
    @Override
    public List<String> check(RegionalLimitBreachAgreement item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
