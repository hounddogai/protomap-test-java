package com.acme.finance.credit.creditline.budget;

import java.util.ArrayList;
import java.util.List;

public record CreditLineAgreementCurrencyLengthRule(int maxLength) implements CreditLineAgreementRule {
    @Override
    public List<String> check(CreditLineAgreement item) {
        int size = item.getCurrency().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("currency is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
