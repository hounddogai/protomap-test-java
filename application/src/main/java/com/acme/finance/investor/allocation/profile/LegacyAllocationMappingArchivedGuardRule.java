package com.acme.finance.investor.allocation.profile;

import java.util.ArrayList;
import java.util.List;

public record LegacyAllocationMappingArchivedGuardRule(int limit) implements LegacyAllocationMappingRule {
    @Override
    public List<String> check(LegacyAllocationMapping item) {
        if (item.isArchived() && item.getBatchSize() > limit) {
            return new ArrayList<>(List.of(
                    String.format("batch size %s exceeds %s while archived", item.getBatchSize(), limit)));
        }
        return new ArrayList<>();
    }
}
