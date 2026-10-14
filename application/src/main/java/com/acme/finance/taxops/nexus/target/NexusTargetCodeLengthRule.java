package com.acme.finance.taxops.nexus.target;

import java.util.ArrayList;
import java.util.List;

public record NexusTargetCodeLengthRule(int maxLength) implements NexusTargetRule {
    @Override
    public List<String> check(NexusTarget item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
