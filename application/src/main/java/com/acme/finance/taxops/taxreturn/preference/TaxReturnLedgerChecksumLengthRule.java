package com.acme.finance.taxops.taxreturn.preference;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnLedgerChecksumLengthRule(int maxLength) implements TaxReturnLedgerRule {
    @Override
    public List<String> check(TaxReturnLedger item) {
        int size = item.getChecksum().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("checksum is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
