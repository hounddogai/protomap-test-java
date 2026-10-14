package com.acme.finance.fpna.allocation.variance;

import java.util.ArrayList;
import java.util.List;

public record ScheduledAllocationDigestNameLengthRule(int maxLength) implements ScheduledAllocationDigestRule {
    @Override
    public List<String> check(ScheduledAllocationDigest item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
