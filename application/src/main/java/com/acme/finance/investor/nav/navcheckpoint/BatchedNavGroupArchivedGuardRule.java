package com.acme.finance.investor.nav.navcheckpoint;

import java.util.ArrayList;
import java.util.List;

public record BatchedNavGroupArchivedGuardRule(double limit) implements BatchedNavGroupRule {
    @Override
    public List<String> check(BatchedNavGroup item) {
        if (item.isArchived() && item.getFloorValue() > limit) {
            return new ArrayList<>(List.of(
                    String.format("floor value %s exceeds %s while archived", item.getFloorValue(), limit)));
        }
        return new ArrayList<>();
    }
}
