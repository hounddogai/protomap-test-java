package com.acme.finance.regreport.filing.tier;

import java.util.ArrayList;
import java.util.List;

public record StrictFilingRequestPinnedGuardRule(int limit) implements StrictFilingRequestRule {
    @Override
    public List<String> check(StrictFilingRequest item) {
        if (item.isPinned() && item.getCreatedAt() > limit) {
            return new ArrayList<>(List.of(
                    String.format("created at %s exceeds %s while pinned", item.getCreatedAt(), limit)));
        }
        return new ArrayList<>();
    }
}
