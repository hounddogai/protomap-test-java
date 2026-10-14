package com.acme.finance.regreport.template.plan;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record TemplateDigestCodePrefixRule(String prefix) implements TemplateDigestRule {
    @Override
    public List<String> check(TemplateDigest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
