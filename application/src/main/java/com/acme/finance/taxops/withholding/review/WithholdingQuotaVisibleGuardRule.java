package com.acme.finance.taxops.withholding.review;

import java.util.ArrayList;
import java.util.List;

public record WithholdingQuotaVisibleGuardRule(int limit) implements WithholdingQuotaRule {
    @Override
    public List<String> check(WithholdingQuota item) {
        if (item.isVisible() && item.getEndsAt() > limit) {
            return new ArrayList<>(List.of(
                    String.format("ends at %s exceeds %s while visible", item.getEndsAt(), limit)));
        }
        return new ArrayList<>();
    }
}
