package com.acme.finance.closeops.journal.agreement;

import java.util.ArrayList;
import java.util.List;

public record CappedJournalAgreementRequiredSummaryRule(String message) implements CappedJournalAgreementRule {
    @Override
    public List<String> check(CappedJournalAgreement item) {
        if ("".equals(item.getSummary().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
