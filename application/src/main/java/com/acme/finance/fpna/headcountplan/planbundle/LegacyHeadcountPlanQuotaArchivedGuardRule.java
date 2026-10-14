package com.acme.finance.fpna.headcountplan.planbundle;

import java.util.ArrayList;
import java.util.List;

public record LegacyHeadcountPlanQuotaArchivedGuardRule(double limit) implements LegacyHeadcountPlanQuotaRule {
    @Override
    public List<String> check(LegacyHeadcountPlanQuota item) {
        if (item.isArchived() && item.getCost() > limit) {
            return new ArrayList<>(List.of(String.format("cost %s exceeds %s while archived", item.getCost(), limit)));
        }
        return new ArrayList<>();
    }
}
