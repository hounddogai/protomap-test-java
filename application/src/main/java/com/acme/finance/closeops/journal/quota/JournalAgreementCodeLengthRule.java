package com.acme.finance.closeops.journal.quota;

import java.util.ArrayList;
import java.util.List;

public record JournalAgreementCodeLengthRule(int maxLength) implements JournalAgreementRule {
    @Override
    public List<String> check(JournalAgreement item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
