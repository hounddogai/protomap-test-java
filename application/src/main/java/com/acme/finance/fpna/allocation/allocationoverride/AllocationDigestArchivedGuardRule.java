package com.acme.finance.fpna.allocation.allocationoverride;

import java.util.ArrayList;
import java.util.List;

public record AllocationDigestArchivedGuardRule(int limit) implements AllocationDigestRule {
    @Override
    public List<String> check(AllocationDigest item) {
        if (item.isArchived() && item.getQuantity() > limit) {
            return new ArrayList<>(List.of(
                    String.format("quantity %s exceeds %s while archived", item.getQuantity(), limit)));
        }
        return new ArrayList<>();
    }
}
