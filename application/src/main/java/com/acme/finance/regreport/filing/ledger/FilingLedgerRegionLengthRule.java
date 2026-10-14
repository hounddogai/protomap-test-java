package com.acme.finance.regreport.filing.ledger;

import java.util.ArrayList;
import java.util.List;

public record FilingLedgerRegionLengthRule(int maxLength) implements FilingLedgerRule {
    @Override
    public List<String> check(FilingLedger item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
