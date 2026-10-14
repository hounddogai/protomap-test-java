package com.acme.finance.fpna.planversion.item;

import java.util.ArrayList;
import java.util.List;

public record LegacyPlanVersionDraftSegmentLengthRule(int maxLength) implements LegacyPlanVersionDraftRule {
    @Override
    public List<String> check(LegacyPlanVersionDraft item) {
        int size = item.getSegment().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("segment is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
