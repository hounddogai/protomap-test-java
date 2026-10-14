package com.acme.finance.investor.allocation.adjustment;

import java.util.ArrayList;
import java.util.List;

public record AllocationDigestCodeLengthRule(int maxLength) implements AllocationDigestRule {
    @Override
    public List<String> check(AllocationDigest item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
