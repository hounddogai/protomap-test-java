package com.acme.finance.closeops.consolidation.agreement;

import java.util.ArrayList;
import java.util.List;

public record PendingConsolidationAgreementContactEmailLengthRule(
        int maxLength) implements PendingConsolidationAgreementRule {
    @Override
    public List<String> check(PendingConsolidationAgreement item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
