package com.acme.finance.regreport.template.exception;

import java.util.ArrayList;
import java.util.List;

public record RegionalTemplateDigestRequiredNameRule(String message) implements RegionalTemplateDigestRule {
    @Override
    public List<String> check(RegionalTemplateDigest item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
