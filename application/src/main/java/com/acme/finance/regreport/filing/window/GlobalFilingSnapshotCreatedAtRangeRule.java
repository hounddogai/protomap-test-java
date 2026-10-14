package com.acme.finance.regreport.filing.window;

import java.util.ArrayList;
import java.util.List;

public record GlobalFilingSnapshotCreatedAtRangeRule(int min, int max) implements GlobalFilingSnapshotRule {
    @Override
    public List<String> check(GlobalFilingSnapshot item) {
        int value = item.getCreatedAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("created at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
