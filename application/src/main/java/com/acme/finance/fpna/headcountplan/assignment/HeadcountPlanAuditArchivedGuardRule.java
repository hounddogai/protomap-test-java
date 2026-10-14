package com.acme.finance.fpna.headcountplan.assignment;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanAuditArchivedGuardRule(int limit) implements HeadcountPlanAuditRule {
    @Override
    public List<String> check(HeadcountPlanAudit item) {
        if (item.isArchived() && item.getExpiresAt() > limit) {
            return new ArrayList<>(List.of(
                    String.format("expires at %s exceeds %s while archived", item.getExpiresAt(), limit)));
        }
        return new ArrayList<>();
    }
}
