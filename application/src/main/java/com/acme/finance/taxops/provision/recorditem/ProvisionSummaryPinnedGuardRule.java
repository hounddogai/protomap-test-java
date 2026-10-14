package com.acme.finance.taxops.provision.recorditem;

import java.util.ArrayList;
import java.util.List;

public record ProvisionSummaryPinnedGuardRule(double limit) implements ProvisionSummaryRule {
    @Override
    public List<String> check(ProvisionSummary item) {
        if (item.isPinned() && item.getScore() > limit) {
            return new ArrayList<>(List.of(String.format("score %s exceeds %s while pinned", item.getScore(), limit)));
        }
        return new ArrayList<>();
    }
}
