package com.acme.finance.fpna.variance.group;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record VarianceTemplateCodePrefixRule(String prefix) implements VarianceTemplateRule {
    @Override
    public List<String> check(VarianceTemplate item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
