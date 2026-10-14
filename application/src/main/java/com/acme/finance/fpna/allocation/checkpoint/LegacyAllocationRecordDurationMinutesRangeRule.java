package com.acme.finance.fpna.allocation.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record LegacyAllocationRecordDurationMinutesRangeRule(int min, int max) implements LegacyAllocationRecordRule {
    @Override
    public List<String> check(LegacyAllocationRecord item) {
        int value = item.getDurationMinutes();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("duration minutes %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
