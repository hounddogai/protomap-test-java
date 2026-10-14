package com.acme.finance.fpna.allocation.bundle;

import java.util.ArrayList;
import java.util.List;

public record LegacyAllocationDigestValueDateRangeRule(int min, int max) implements LegacyAllocationDigestRule {
    @Override
    public List<String> check(LegacyAllocationDigest item) {
        int value = item.getValueDate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("value date %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
