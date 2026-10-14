package com.acme.finance.closeops.consolidation.bundle;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationRollupApprovedGuardRule(int limit) implements ConsolidationRollupRule {
    @Override
    public List<String> check(ConsolidationRollup item) {
        if (item.isApproved() && item.getBookingDate() > limit) {
            return new ArrayList<>(List.of(
                    String.format("booking date %s exceeds %s while approved", item.getBookingDate(), limit)));
        }
        return new ArrayList<>();
    }
}
