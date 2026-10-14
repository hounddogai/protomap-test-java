package com.acme.finance.leasing.rightofuse.mapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CappedRightOfUseSlotCodePrefixRule(String prefix) implements CappedRightOfUseSlotRule {
    @Override
    public List<String> check(CappedRightOfUseSlot item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
