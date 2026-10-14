package com.acme.finance.taxops.nexus.proposal;

import java.util.ArrayList;
import java.util.List;

public record NexusEntryCodeLengthRule(int maxLength) implements NexusEntryRule {
    @Override
    public List<String> check(NexusEntry item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
