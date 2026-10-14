package com.acme.finance.leasing.rightofuse.exception;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LenientRightOfUseSlotCodePrefixRule(String prefix) implements LenientRightOfUseSlotRule {
    @Override
    public List<String> check(LenientRightOfUseSlot item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
