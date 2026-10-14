package com.acme.finance.fpna.allocation.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record LegacyAllocationRecordPinnedGuardRule(int limit) implements LegacyAllocationRecordRule {
    @Override
    public List<String> check(LegacyAllocationRecord item) {
        if (item.isPinned() && item.getEndsAt() > limit) {
            return new ArrayList<>(List.of(
                    String.format("ends at %s exceeds %s while pinned", item.getEndsAt(), limit)));
        }
        return new ArrayList<>();
    }
}
