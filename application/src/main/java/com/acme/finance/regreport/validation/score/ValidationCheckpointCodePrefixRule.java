package com.acme.finance.regreport.validation.score;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ValidationCheckpointCodePrefixRule(String prefix) implements ValidationCheckpointRule {
    @Override
    public List<String> check(ValidationCheckpoint item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
