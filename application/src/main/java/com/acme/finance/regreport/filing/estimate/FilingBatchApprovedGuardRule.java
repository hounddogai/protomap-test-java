package com.acme.finance.regreport.filing.estimate;

import java.util.ArrayList;
import java.util.List;

public record FilingBatchApprovedGuardRule(int limit) implements FilingBatchRule {
    @Override
    public List<String> check(FilingBatch item) {
        if (item.isApproved() && item.getGraceDays() > limit) {
            return new ArrayList<>(List.of(
                    String.format("grace days %s exceeds %s while approved", item.getGraceDays(), limit)));
        }
        return new ArrayList<>();
    }
}
