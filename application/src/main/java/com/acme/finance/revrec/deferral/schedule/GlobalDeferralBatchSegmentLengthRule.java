package com.acme.finance.revrec.deferral.schedule;

import java.util.ArrayList;
import java.util.List;

public record GlobalDeferralBatchSegmentLengthRule(int maxLength) implements GlobalDeferralBatchRule {
    @Override
    public List<String> check(GlobalDeferralBatch item) {
        int size = item.getSegment().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("segment is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
