package com.acme.finance.taxops.nexus.proposal;

import java.util.ArrayList;
import java.util.List;

public record NexusClaimCodeLengthRule(int maxLength) implements NexusClaimRule {
    @Override
    public List<String> check(NexusClaim item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
