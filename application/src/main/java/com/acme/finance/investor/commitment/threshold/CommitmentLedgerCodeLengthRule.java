package com.acme.finance.investor.commitment.threshold;

import java.util.ArrayList;
import java.util.List;

public record CommitmentLedgerCodeLengthRule(int maxLength) implements CommitmentLedgerRule {
    @Override
    public List<String> check(CommitmentLedger item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
