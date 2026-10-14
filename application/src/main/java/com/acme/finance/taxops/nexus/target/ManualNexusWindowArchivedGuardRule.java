package com.acme.finance.taxops.nexus.target;

import java.util.ArrayList;
import java.util.List;

public record ManualNexusWindowArchivedGuardRule(int limit) implements ManualNexusWindowRule {
    @Override
    public List<String> check(ManualNexusWindow item) {
        if (item.isArchived() && item.getGraceDays() > limit) {
            return new ArrayList<>(List.of(
                    String.format("grace days %s exceeds %s while archived", item.getGraceDays(), limit)));
        }
        return new ArrayList<>();
    }
}
