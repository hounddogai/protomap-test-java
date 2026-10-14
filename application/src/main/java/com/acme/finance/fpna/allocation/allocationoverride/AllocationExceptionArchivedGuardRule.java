package com.acme.finance.fpna.allocation.allocationoverride;

import java.util.ArrayList;
import java.util.List;

public record AllocationExceptionArchivedGuardRule(int limit) implements AllocationExceptionRule {
    @Override
    public List<String> check(AllocationException item) {
        if (item.isArchived() && item.getStartsAt() > limit) {
            return new ArrayList<>(List.of(
                    String.format("starts at %s exceeds %s while archived", item.getStartsAt(), limit)));
        }
        return new ArrayList<>();
    }
}
