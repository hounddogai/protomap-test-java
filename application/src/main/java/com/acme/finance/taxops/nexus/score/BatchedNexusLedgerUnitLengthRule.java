package com.acme.finance.taxops.nexus.score;

import java.util.ArrayList;
import java.util.List;

public record BatchedNexusLedgerUnitLengthRule(int maxLength) implements BatchedNexusLedgerRule {
    @Override
    public List<String> check(BatchedNexusLedger item) {
        int size = item.getUnit().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("unit is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
