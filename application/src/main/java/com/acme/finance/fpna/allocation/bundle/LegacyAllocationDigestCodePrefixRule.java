package com.acme.finance.fpna.allocation.bundle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LegacyAllocationDigestCodePrefixRule(String prefix) implements LegacyAllocationDigestRule {
    @Override
    public List<String> check(LegacyAllocationDigest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
