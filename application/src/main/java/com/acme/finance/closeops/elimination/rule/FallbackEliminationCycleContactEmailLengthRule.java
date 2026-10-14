package com.acme.finance.closeops.elimination.rule;

import java.util.ArrayList;
import java.util.List;

public record FallbackEliminationCycleContactEmailLengthRule(int maxLength) implements FallbackEliminationCycleRule {
    @Override
    public List<String> check(FallbackEliminationCycle item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
