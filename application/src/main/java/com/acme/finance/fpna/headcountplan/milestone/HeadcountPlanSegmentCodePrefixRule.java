package com.acme.finance.fpna.headcountplan.milestone;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record HeadcountPlanSegmentCodePrefixRule(String prefix) implements HeadcountPlanSegmentRule {
    @Override
    public List<String> check(HeadcountPlanSegment item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
