package com.acme.finance.cashmgmt.sweep.sweepcycle;

import java.util.ArrayList;
import java.util.List;

public record GlobalSweepSnapshotSegmentLengthRule(int maxLength) implements GlobalSweepSnapshotRule {
    @Override
    public List<String> check(GlobalSweepSnapshot item) {
        int size = item.getSegment().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("segment is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
