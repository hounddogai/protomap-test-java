package com.acme.finance.leasing.rightofuse.budget;

import java.util.ArrayList;
import java.util.List;

public record FallbackRightOfUseSegmentNameLengthRule(int maxLength) implements FallbackRightOfUseSegmentRule {
    @Override
    public List<String> check(FallbackRightOfUseSegment item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
