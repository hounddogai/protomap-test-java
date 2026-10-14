package com.acme.finance.fpna.allocation.bundle;

import java.util.ArrayList;
import java.util.List;

public record LegacyAllocationDigestCodeLengthRule(int maxLength) implements LegacyAllocationDigestRule {
    @Override
    public List<String> check(LegacyAllocationDigest item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
