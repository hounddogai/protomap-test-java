package com.acme.finance.fpna.headcountplan.claim;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanQuotaVisibleGuardRule(double limit) implements HeadcountPlanQuotaRule {
    @Override
    public List<String> check(HeadcountPlanQuota item) {
        if (item.isVisible() && item.getTaxRate() > limit) {
            return new ArrayList<>(List.of(
                    String.format("tax rate %s exceeds %s while visible", item.getTaxRate(), limit)));
        }
        return new ArrayList<>();
    }
}
