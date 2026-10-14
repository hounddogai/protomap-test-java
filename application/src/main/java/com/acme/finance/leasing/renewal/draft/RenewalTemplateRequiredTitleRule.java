package com.acme.finance.leasing.renewal.draft;

import java.util.ArrayList;
import java.util.List;

public record RenewalTemplateRequiredTitleRule(String message) implements RenewalTemplateRule {
    @Override
    public List<String> check(RenewalTemplate item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
