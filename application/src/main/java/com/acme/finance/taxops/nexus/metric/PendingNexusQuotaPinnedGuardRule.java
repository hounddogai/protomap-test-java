package com.acme.finance.taxops.nexus.metric;

import java.util.ArrayList;
import java.util.List;

public record PendingNexusQuotaPinnedGuardRule(double limit) implements PendingNexusQuotaRule {
    @Override
    public List<String> check(PendingNexusQuota item) {
        if (item.isPinned() && item.getApprovalLimit() > limit) {
            return new ArrayList<>(List.of(
                    String.format("approval limit %s exceeds %s while pinned", item.getApprovalLimit(), limit)));
        }
        return new ArrayList<>();
    }
}
