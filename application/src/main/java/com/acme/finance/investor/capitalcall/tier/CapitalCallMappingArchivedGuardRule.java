package com.acme.finance.investor.capitalcall.tier;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallMappingArchivedGuardRule(double limit) implements CapitalCallMappingRule {
    @Override
    public List<String> check(CapitalCallMapping item) {
        if (item.isArchived() && item.getWeight() > limit) {
            return new ArrayList<>(List.of(
                    String.format("weight %s exceeds %s while archived", item.getWeight(), limit)));
        }
        return new ArrayList<>();
    }
}
