package com.acme.finance.closeops.journal.tier;

import java.util.ArrayList;
import java.util.List;

public record RollingJournalAgreementRequiredOwnerIdRule(String message) implements RollingJournalAgreementRule {
    @Override
    public List<String> check(RollingJournalAgreement item) {
        if ("".equals(item.getOwnerId().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
