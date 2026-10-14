package com.acme.finance.taxops.nexus.entry;

import java.util.ArrayList;
import java.util.List;

public record NexusRequestNotesLengthRule(int maxLength) implements NexusRequestRule {
    @Override
    public List<String> check(NexusRequest item) {
        int size = item.getNotes().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("notes is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
