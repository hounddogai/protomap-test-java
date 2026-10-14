package com.acme.finance.revrec.contract.segment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LenientContractSegmentCodePrefixRule(String prefix) implements LenientContractSegmentRule {
    @Override
    public List<String> check(LenientContractSegment item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
