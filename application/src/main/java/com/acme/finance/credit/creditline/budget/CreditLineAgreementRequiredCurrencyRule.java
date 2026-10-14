package com.acme.finance.credit.creditline.budget;

import java.util.ArrayList;
import java.util.List;

public record CreditLineAgreementRequiredCurrencyRule(String message) implements CreditLineAgreementRule {
    @Override
    public List<String> check(CreditLineAgreement item) {
        if ("".equals(item.getCurrency().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
