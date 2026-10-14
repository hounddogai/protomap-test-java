package com.acme.finance.investor.fund.fundsnapshot;

import java.util.ArrayList;
import java.util.List;

public record StrictFundSnapshotInvoiceRefLengthRule(int maxLength) implements StrictFundSnapshotRule {
    @Override
    public List<String> check(StrictFundSnapshot item) {
        int size = item.getInvoiceRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("invoice ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
