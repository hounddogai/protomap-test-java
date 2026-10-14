package com.acme.finance.closeops.journal.agreement;

import java.util.ArrayList;
import java.util.List;

public record JournalDigestRequiredCodeRule(String message) implements JournalDigestRule {
    @Override
    public List<String> check(JournalDigest item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
