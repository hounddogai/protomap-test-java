package com.acme.finance.taxops.nexus.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record NexusOverridePhoneLengthRule(int maxLength) implements NexusOverrideRule {
    @Override
    public List<String> check(NexusOverride item) {
        int size = item.getPhone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("phone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
