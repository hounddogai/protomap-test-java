package com.acme.finance.investor.allocation.profile;

import java.util.ArrayList;
import java.util.List;

public record AllocationDraftRequiredRegionRule(String message) implements AllocationDraftRule {
    @Override
    public List<String> check(AllocationDraft item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
