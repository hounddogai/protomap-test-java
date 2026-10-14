package com.acme.finance.closeops.journal.quota;

import java.util.ArrayList;
import java.util.List;

public record JournalQuotaRequiredCategoryRule(String message) implements JournalQuotaRule {
    @Override
    public List<String> check(JournalQuota item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
