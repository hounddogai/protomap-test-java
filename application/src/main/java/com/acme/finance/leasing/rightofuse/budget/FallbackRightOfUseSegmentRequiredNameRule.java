package com.acme.finance.leasing.rightofuse.budget;

import java.util.ArrayList;
import java.util.List;

public record FallbackRightOfUseSegmentRequiredNameRule(String message) implements FallbackRightOfUseSegmentRule {
    @Override
    public List<String> check(FallbackRightOfUseSegment item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
