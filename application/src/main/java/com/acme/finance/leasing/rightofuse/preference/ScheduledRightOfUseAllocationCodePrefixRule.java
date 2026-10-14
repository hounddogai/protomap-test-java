package com.acme.finance.leasing.rightofuse.preference;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ScheduledRightOfUseAllocationCodePrefixRule(String prefix) implements ScheduledRightOfUseAllocationRule {
    @Override
    public List<String> check(ScheduledRightOfUseAllocation item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
