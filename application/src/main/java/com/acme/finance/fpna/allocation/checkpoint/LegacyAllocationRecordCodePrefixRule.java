package com.acme.finance.fpna.allocation.checkpoint;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LegacyAllocationRecordCodePrefixRule(String prefix) implements LegacyAllocationRecordRule {
    @Override
    public List<String> check(LegacyAllocationRecord item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
