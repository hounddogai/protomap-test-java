package com.acme.finance.closeops.journal.quota;

import java.util.ArrayList;
import java.util.List;

public record JournalAgreementRequiredCountryRule(String message) implements JournalAgreementRule {
    @Override
    public List<String> check(JournalAgreement item) {
        if ("".equals(item.getCountry().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
