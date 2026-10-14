package com.acme.finance.investor.capitalcall.tier;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallTemplateApprovedGuardRule(int limit) implements CapitalCallTemplateRule {
    @Override
    public List<String> check(CapitalCallTemplate item) {
        if (item.isApproved() && item.getUpdatedAt() > limit) {
            return new ArrayList<>(List.of(
                    String.format("updated at %s exceeds %s while approved", item.getUpdatedAt(), limit)));
        }
        return new ArrayList<>();
    }
}
