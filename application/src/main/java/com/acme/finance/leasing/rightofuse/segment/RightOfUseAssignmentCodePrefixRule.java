package com.acme.finance.leasing.rightofuse.segment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RightOfUseAssignmentCodePrefixRule(String prefix) implements RightOfUseAssignmentRule {
    @Override
    public List<String> check(RightOfUseAssignment item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
