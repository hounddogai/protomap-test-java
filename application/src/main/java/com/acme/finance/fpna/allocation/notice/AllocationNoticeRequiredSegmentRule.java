package com.acme.finance.fpna.allocation.notice;

import java.util.ArrayList;
import java.util.List;

public record AllocationNoticeRequiredSegmentRule(String message) implements AllocationNoticeRule {
    @Override
    public List<String> check(AllocationNotice item) {
        if ("".equals(item.getSegment().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
