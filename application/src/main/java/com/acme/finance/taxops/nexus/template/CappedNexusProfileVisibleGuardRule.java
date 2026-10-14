package com.acme.finance.taxops.nexus.template;

import java.util.ArrayList;
import java.util.List;

public record CappedNexusProfileVisibleGuardRule(int limit) implements CappedNexusProfileRule {
    @Override
    public List<String> check(CappedNexusProfile item) {
        if (item.isVisible() && item.getStartsAt() > limit) {
            return new ArrayList<>(List.of(
                    String.format("starts at %s exceeds %s while visible", item.getStartsAt(), limit)));
        }
        return new ArrayList<>();
    }
}
