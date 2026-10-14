package com.acme.finance.credit.creditline.slot;

import java.util.ArrayList;
import java.util.List;

public record PendingCreditLineAgreementTitleLengthRule(int maxLength) implements PendingCreditLineAgreementRule {
    @Override
    public List<String> check(PendingCreditLineAgreement item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
