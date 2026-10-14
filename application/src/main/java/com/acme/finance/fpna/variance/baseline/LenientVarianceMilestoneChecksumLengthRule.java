package com.acme.finance.fpna.variance.baseline;

import java.util.ArrayList;
import java.util.List;

public record LenientVarianceMilestoneChecksumLengthRule(int maxLength) implements LenientVarianceMilestoneRule {
    @Override
    public List<String> check(LenientVarianceMilestone item) {
        int size = item.getChecksum().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("checksum is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
