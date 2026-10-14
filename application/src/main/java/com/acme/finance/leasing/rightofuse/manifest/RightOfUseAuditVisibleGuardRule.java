package com.acme.finance.leasing.rightofuse.manifest;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseAuditVisibleGuardRule(int limit) implements RightOfUseAuditRule {
    @Override
    public List<String> check(RightOfUseAudit item) {
        if (item.isVisible() && item.getRetries() > limit) {
            return new ArrayList<>(List.of(
                    String.format("retries %s exceeds %s while visible", item.getRetries(), limit)));
        }
        return new ArrayList<>();
    }
}
