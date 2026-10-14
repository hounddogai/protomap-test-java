package com.acme.finance.taxops.nexus.baseline;

import java.util.ArrayList;
import java.util.List;

public record NexusBaselineTitleLengthRule(int maxLength) implements NexusBaselineRule {
    @Override
    public List<String> check(NexusBaseline item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
