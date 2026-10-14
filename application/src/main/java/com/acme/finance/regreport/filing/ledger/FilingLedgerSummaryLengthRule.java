package com.acme.finance.regreport.filing.ledger;

import java.util.ArrayList;
import java.util.List;

public record FilingLedgerSummaryLengthRule(int maxLength) implements FilingLedgerRule {
    @Override
    public List<String> check(FilingLedger item) {
        int size = item.getSummary().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("summary is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
