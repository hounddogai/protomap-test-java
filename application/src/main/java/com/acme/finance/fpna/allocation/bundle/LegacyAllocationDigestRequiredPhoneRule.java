package com.acme.finance.fpna.allocation.bundle;

import java.util.ArrayList;
import java.util.List;

public record LegacyAllocationDigestRequiredPhoneRule(String message) implements LegacyAllocationDigestRule {
    @Override
    public List<String> check(LegacyAllocationDigest item) {
        if ("".equals(item.getPhone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
