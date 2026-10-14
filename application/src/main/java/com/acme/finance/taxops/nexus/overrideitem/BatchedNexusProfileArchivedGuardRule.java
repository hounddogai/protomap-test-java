package com.acme.finance.taxops.nexus.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record BatchedNexusProfileArchivedGuardRule(double limit) implements BatchedNexusProfileRule {
    @Override
    public List<String> check(BatchedNexusProfile item) {
        if (item.isArchived() && item.getMinimum() > limit) {
            return new ArrayList<>(List.of(
                    String.format("minimum %s exceeds %s while archived", item.getMinimum(), limit)));
        }
        return new ArrayList<>();
    }
}
