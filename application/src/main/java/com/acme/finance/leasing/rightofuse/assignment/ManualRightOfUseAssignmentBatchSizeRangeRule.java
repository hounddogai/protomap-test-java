package com.acme.finance.leasing.rightofuse.assignment;

import java.util.ArrayList;
import java.util.List;

public record ManualRightOfUseAssignmentBatchSizeRangeRule(int min, int max) implements ManualRightOfUseAssignmentRule {
    @Override
    public List<String> check(ManualRightOfUseAssignment item) {
        int value = item.getBatchSize();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("batch size %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
