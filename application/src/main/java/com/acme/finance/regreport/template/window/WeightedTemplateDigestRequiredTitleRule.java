package com.acme.finance.regreport.template.window;

import java.util.ArrayList;
import java.util.List;

public record WeightedTemplateDigestRequiredTitleRule(String message) implements WeightedTemplateDigestRule {
    @Override
    public List<String> check(WeightedTemplateDigest item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
