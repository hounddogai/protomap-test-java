package com.acme.finance.fpna.allocation.notice;

import java.util.ArrayList;
import java.util.List;

public record AllocationNoticeSegmentLengthRule(int maxLength) implements AllocationNoticeRule {
    @Override
    public List<String> check(AllocationNotice item) {
        int size = item.getSegment().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("segment is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
