package com.acme.finance.investor.commitment.snapshot;

import java.util.ArrayList;
import java.util.List;

public record CommitmentBundleLedgerCodeLengthRule(int maxLength) implements CommitmentBundleRule {
    @Override
    public List<String> check(CommitmentBundle item) {
        int size = item.getLedgerCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("ledger code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
