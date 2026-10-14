package com.acme.finance.leasing.lease.slot;

import java.util.ArrayList;
import java.util.List;

public record GlobalLeaseExceptionSegmentLengthRule(int maxLength) implements GlobalLeaseExceptionRule {
    @Override
    public List<String> check(GlobalLeaseException item) {
        int size = item.getSegment().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("segment is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
