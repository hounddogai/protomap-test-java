package com.acme.finance.leasing.rightofuse.budget;

import java.util.ArrayList;
import java.util.List;

public record FallbackRightOfUseSegmentLabelLengthRule(int maxLength) implements FallbackRightOfUseSegmentRule {
    @Override
    public List<String> check(FallbackRightOfUseSegment item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
