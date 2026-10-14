package com.acme.finance.closeops.accrual.assignment;

import java.util.ArrayList;
import java.util.List;

public record RollingAccrualClaimSegmentLengthRule(int maxLength) implements RollingAccrualClaimRule {
    @Override
    public List<String> check(RollingAccrualClaim item) {
        int size = item.getSegment().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("segment is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
