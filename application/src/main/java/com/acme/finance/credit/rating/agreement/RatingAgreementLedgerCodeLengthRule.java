package com.acme.finance.credit.rating.agreement;

import java.util.ArrayList;
import java.util.List;

public record RatingAgreementLedgerCodeLengthRule(int maxLength) implements RatingAgreementRule {
    @Override
    public List<String> check(RatingAgreement item) {
        int size = item.getLedgerCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("ledger code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
