package com.acme.finance.taxops.nexus.adjustment;

import java.util.ArrayList;
import java.util.List;

public record NexusGroupPhoneLengthRule(int maxLength) implements NexusGroupRule {
    @Override
    public List<String> check(NexusGroup item) {
        int size = item.getPhone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("phone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
