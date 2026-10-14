package com.acme.finance.investor.commitment.snapshot;

import java.util.ArrayList;
import java.util.List;

public record CommitmentBundleInvoiceRefLengthRule(int maxLength) implements CommitmentBundleRule {
    @Override
    public List<String> check(CommitmentBundle item) {
        int size = item.getInvoiceRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("invoice ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
