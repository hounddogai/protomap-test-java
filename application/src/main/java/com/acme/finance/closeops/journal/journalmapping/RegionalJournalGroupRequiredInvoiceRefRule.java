package com.acme.finance.closeops.journal.journalmapping;

import java.util.ArrayList;
import java.util.List;

public record RegionalJournalGroupRequiredInvoiceRefRule(String message) implements RegionalJournalGroupRule {
    @Override
    public List<String> check(RegionalJournalGroup item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
