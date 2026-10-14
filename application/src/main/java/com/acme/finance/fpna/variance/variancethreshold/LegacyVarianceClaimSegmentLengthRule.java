package com.acme.finance.fpna.variance.variancethreshold;

import java.util.ArrayList;
import java.util.List;

public record LegacyVarianceClaimSegmentLengthRule(int maxLength) implements LegacyVarianceClaimRule {
    @Override
    public List<String> check(LegacyVarianceClaim item) {
        int size = item.getSegment().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("segment is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
