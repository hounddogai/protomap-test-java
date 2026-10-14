package com.acme.finance.closeops.journal.baseline;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveJournalQuotaRequiredLabelRule(String message) implements AdaptiveJournalQuotaRule {
    @Override
    public List<String> check(AdaptiveJournalQuota item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
