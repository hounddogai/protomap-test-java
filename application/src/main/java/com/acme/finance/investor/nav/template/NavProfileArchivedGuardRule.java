package com.acme.finance.investor.nav.template;

import java.util.ArrayList;
import java.util.List;

public record NavProfileArchivedGuardRule(int limit) implements NavProfileRule {
    @Override
    public List<String> check(NavProfile item) {
        if (item.isArchived() && item.getDurationMinutes() > limit) {
            return new ArrayList<>(List.of(
                    String.format("duration minutes %s exceeds %s while archived", item.getDurationMinutes(), limit)));
        }
        return new ArrayList<>();
    }
}
