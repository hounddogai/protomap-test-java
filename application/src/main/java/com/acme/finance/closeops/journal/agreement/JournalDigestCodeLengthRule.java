package com.acme.finance.closeops.journal.agreement;

import java.util.ArrayList;
import java.util.List;

public record JournalDigestCodeLengthRule(int maxLength) implements JournalDigestRule {
    @Override
    public List<String> check(JournalDigest item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
