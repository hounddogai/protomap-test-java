package com.acme.finance.cashmgmt.bankstatement.variance;

import java.util.ArrayList;
import java.util.List;

public record WeightedBankStatementSnapshotRequiredCounterpartyRule(
        String message) implements WeightedBankStatementSnapshotRule {
    @Override
    public List<String> check(WeightedBankStatementSnapshot item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
