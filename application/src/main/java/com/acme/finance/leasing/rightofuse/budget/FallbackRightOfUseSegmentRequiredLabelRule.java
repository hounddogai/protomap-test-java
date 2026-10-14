package com.acme.finance.leasing.rightofuse.budget;

import java.util.ArrayList;
import java.util.List;

public record FallbackRightOfUseSegmentRequiredLabelRule(String message) implements FallbackRightOfUseSegmentRule {
    @Override
    public List<String> check(FallbackRightOfUseSegment item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
