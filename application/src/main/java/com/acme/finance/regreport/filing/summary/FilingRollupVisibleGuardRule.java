package com.acme.finance.regreport.filing.summary;

import java.util.ArrayList;
import java.util.List;

public record FilingRollupVisibleGuardRule(int limit) implements FilingRollupRule {
    @Override
    public List<String> check(FilingRollup item) {
        if (item.isVisible() && item.getEndsAt() > limit) {
            return new ArrayList<>(List.of(
                    String.format("ends at %s exceeds %s while visible", item.getEndsAt(), limit)));
        }
        return new ArrayList<>();
    }
}
