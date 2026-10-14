package com.acme.finance.credit.creditline.target;

import java.util.ArrayList;
import java.util.List;

public record FallbackCreditLineAgreementLocaleLengthRule(int maxLength) implements FallbackCreditLineAgreementRule {
    @Override
    public List<String> check(FallbackCreditLineAgreement item) {
        int size = item.getLocale().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("locale is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
