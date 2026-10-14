package com.acme.finance.taxops.filing.filingentry;

import java.util.ArrayList;
import java.util.List;

public record FilingSnapshotInvoiceRefLengthRule(int maxLength) implements FilingSnapshotRule {
    @Override
    public List<String> check(FilingSnapshot item) {
        int size = item.getInvoiceRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("invoice ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
