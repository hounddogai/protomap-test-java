package com.acme.finance.credit.exposure.defaultexposurebundle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ExposureCheckpointCodePrefixRule(String prefix) implements ExposureCheckpointRule {
    @Override
    public List<String> check(ExposureCheckpoint item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
