package com.acme.finance.leasing.rightofuse.allocation;

import java.util.ArrayList;
import java.util.List;

public record WeightedRightOfUseDraftArchivedGuardRule(double limit) implements WeightedRightOfUseDraftRule {
    @Override
    public List<String> check(WeightedRightOfUseDraft item) {
        if (item.isArchived() && item.getFxRate() > limit) {
            return new ArrayList<>(List.of(
                    String.format("fx rate %s exceeds %s while archived", item.getFxRate(), limit)));
        }
        return new ArrayList<>();
    }
}
