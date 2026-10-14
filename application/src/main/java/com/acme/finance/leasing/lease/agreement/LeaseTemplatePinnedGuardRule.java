package com.acme.finance.leasing.lease.agreement;

import java.util.ArrayList;
import java.util.List;

public record LeaseTemplatePinnedGuardRule(double limit) implements LeaseTemplateRule {
    @Override
    public List<String> check(LeaseTemplate item) {
        if (item.isPinned() && item.getApprovalLimit() > limit) {
            return new ArrayList<>(List.of(
                    String.format("approval limit %s exceeds %s while pinned", item.getApprovalLimit(), limit)));
        }
        return new ArrayList<>();
    }
}
