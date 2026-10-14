package com.acme.finance.revrec.contract.ledger;

import java.util.ArrayList;
import java.util.List;

public record ContractLedgerEndsAtRangeRule(int min, int max) implements ContractLedgerRule {
    @Override
    public List<String> check(ContractLedger item) {
        int value = item.getEndsAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ends at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ends at %s is above %s", value, max));
        }
        return problems;
    }
}
