package com.acme.finance.leasing.rightofuse.useplan;

import java.util.ArrayList;
import java.util.List;

public record LegacyRightOfUseAuditEndsAtRangeRule(int min, int max) implements LegacyRightOfUseAuditRule {
    @Override
    public List<String> check(LegacyRightOfUseAudit item) {
        int value = item.getEndsAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ends at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
