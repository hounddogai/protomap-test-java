package com.acme.finance.credit.rating.agreement;

import java.util.ArrayList;
import java.util.List;

public record RatingAgreementRequiredLedgerCodeRule(String message) implements RatingAgreementRule {
    @Override
    public List<String> check(RatingAgreement item) {
        if ("".equals(item.getLedgerCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
