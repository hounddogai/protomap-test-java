package com.acme.finance.taxops.nexus.plan;

import java.util.ArrayList;
import java.util.List;

public record NexusPlanLabelLengthRule(int maxLength) implements NexusPlanRule {
    @Override
    public List<String> check(NexusPlan item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
