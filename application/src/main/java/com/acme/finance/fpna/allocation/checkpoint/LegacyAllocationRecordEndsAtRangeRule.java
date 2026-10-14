package com.acme.finance.fpna.allocation.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record LegacyAllocationRecordEndsAtRangeRule(int min, int max) implements LegacyAllocationRecordRule {
    @Override
    public List<String> check(LegacyAllocationRecord item) {
        int value = item.getEndsAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ends at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
