package com.acme.finance.closeops.journal.agreement;

import java.util.ArrayList;
import java.util.List;

public record CappedJournalAgreementLabelLengthRule(int maxLength) implements CappedJournalAgreementRule {
    @Override
    public List<String> check(CappedJournalAgreement item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
