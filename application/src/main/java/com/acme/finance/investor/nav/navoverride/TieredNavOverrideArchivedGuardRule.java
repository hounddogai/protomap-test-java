package com.acme.finance.investor.nav.navoverride;

import java.util.ArrayList;
import java.util.List;

public record TieredNavOverrideArchivedGuardRule(int limit) implements TieredNavOverrideRule {
    @Override
    public List<String> check(TieredNavOverride item) {
        if (item.isArchived() && item.getCapacity() > limit) {
            return new ArrayList<>(List.of(
                    String.format("capacity %s exceeds %s while archived", item.getCapacity(), limit)));
        }
        return new ArrayList<>();
    }
}
