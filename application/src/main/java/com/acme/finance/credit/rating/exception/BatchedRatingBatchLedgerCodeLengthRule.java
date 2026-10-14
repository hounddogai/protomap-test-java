package com.acme.finance.credit.rating.exception;

import java.util.ArrayList;
import java.util.List;

public record BatchedRatingBatchLedgerCodeLengthRule(int maxLength) implements BatchedRatingBatchRule {
    @Override
    public List<String> check(BatchedRatingBatch item) {
        int size = item.getLedgerCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("ledger code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
