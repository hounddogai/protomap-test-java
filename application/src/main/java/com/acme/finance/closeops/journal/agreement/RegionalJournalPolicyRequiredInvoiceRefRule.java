package com.acme.finance.closeops.journal.agreement;

import java.util.ArrayList;
import java.util.List;

public record RegionalJournalPolicyRequiredInvoiceRefRule(String message) implements RegionalJournalPolicyRule {
    @Override
    public List<String> check(RegionalJournalPolicy item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
