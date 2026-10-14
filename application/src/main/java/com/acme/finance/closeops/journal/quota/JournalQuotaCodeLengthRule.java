package com.acme.finance.closeops.journal.quota;

import java.util.ArrayList;
import java.util.List;

public record JournalQuotaCodeLengthRule(int maxLength) implements JournalQuotaRule {
    @Override
    public List<String> check(JournalQuota item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
