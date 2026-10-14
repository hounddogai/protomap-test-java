package com.acme.finance.taxops.filing.filingmanifest;

import java.util.ArrayList;
import java.util.List;

public record GlobalFilingBatchArchivedGuardRule(int limit) implements GlobalFilingBatchRule {
    @Override
    public List<String> check(GlobalFilingBatch item) {
        if (item.isArchived() && item.getCreatedAt() > limit) {
            return new ArrayList<>(List.of(
                    String.format("created at %s exceeds %s while archived", item.getCreatedAt(), limit)));
        }
        return new ArrayList<>();
    }
}
