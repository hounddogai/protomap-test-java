package com.acme.finance.leasing.rightofuse.segment;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseSnapshotArchivedGuardRule(double limit) implements RightOfUseSnapshotRule {
    @Override
    public List<String> check(RightOfUseSnapshot item) {
        if (item.isArchived() && item.getThreshold() > limit) {
            return new ArrayList<>(List.of(
                    String.format("threshold %s exceeds %s while archived", item.getThreshold(), limit)));
        }
        return new ArrayList<>();
    }
}
