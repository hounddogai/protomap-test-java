package com.acme.finance.taxops.nexus.nexusestimate;

import java.util.ArrayList;
import java.util.List;

public record GlobalNexusLedgerTitleLengthRule(int maxLength) implements GlobalNexusLedgerRule {
    @Override
    public List<String> check(GlobalNexusLedger item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
