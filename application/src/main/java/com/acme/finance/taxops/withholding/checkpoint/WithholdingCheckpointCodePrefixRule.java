package com.acme.finance.taxops.withholding.checkpoint;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record WithholdingCheckpointCodePrefixRule(String prefix) implements WithholdingCheckpointRule {
    @Override
    public List<String> check(WithholdingCheckpoint item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
