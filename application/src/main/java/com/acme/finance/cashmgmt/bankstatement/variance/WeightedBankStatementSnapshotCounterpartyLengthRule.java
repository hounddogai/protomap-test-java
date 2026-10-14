package com.acme.finance.cashmgmt.bankstatement.variance;

import java.util.ArrayList;
import java.util.List;

public record WeightedBankStatementSnapshotCounterpartyLengthRule(
        int maxLength) implements WeightedBankStatementSnapshotRule {
    @Override
    public List<String> check(WeightedBankStatementSnapshot item) {
        int size = item.getCounterparty().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("counterparty is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
