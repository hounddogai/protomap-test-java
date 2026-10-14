package com.acme.finance.leasing.rightofuse.checkpoint;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PendingRightOfUseAllocationCodePrefixRule(String prefix) implements PendingRightOfUseAllocationRule {
    @Override
    public List<String> check(PendingRightOfUseAllocation item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
