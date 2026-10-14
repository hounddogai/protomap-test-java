package com.acme.finance.investor.nav.recorditem;

import java.util.ArrayList;
import java.util.List;

public record FallbackNavTemplateRequiredEntityCodeRule(String message) implements FallbackNavTemplateRule {
    @Override
    public List<String> check(FallbackNavTemplate item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
