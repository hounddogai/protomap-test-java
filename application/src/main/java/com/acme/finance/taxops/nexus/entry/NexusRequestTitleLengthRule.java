package com.acme.finance.taxops.nexus.entry;

import java.util.ArrayList;
import java.util.List;

public record NexusRequestTitleLengthRule(int maxLength) implements NexusRequestRule {
    @Override
    public List<String> check(NexusRequest item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
