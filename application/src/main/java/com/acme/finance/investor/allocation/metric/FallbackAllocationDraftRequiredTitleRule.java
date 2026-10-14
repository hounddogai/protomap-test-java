package com.acme.finance.investor.allocation.metric;

import java.util.ArrayList;
import java.util.List;

public record FallbackAllocationDraftRequiredTitleRule(String message) implements FallbackAllocationDraftRule {
    @Override
    public List<String> check(FallbackAllocationDraft item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
