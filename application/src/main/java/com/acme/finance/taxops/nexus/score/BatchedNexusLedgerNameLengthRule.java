package com.acme.finance.taxops.nexus.score;

import java.util.ArrayList;
import java.util.List;

public record BatchedNexusLedgerNameLengthRule(int maxLength) implements BatchedNexusLedgerRule {
    @Override
    public List<String> check(BatchedNexusLedger item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
