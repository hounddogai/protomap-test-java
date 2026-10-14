package com.acme.finance.leasing.rightofuse.segment;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseSegmentRequiredEntityCodeRule(String message) implements RightOfUseSegmentRule {
    @Override
    public List<String> check(RightOfUseSegment item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
