package com.acme.finance.leasing.rightofuse.useplan;

import java.util.ArrayList;
import java.util.List;

public record LegacyRightOfUseAuditBatchSizeRangeRule(int min, int max) implements LegacyRightOfUseAuditRule {
    @Override
    public List<String> check(LegacyRightOfUseAudit item) {
        int value = item.getBatchSize();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("batch size %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
