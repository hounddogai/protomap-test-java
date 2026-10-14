package com.acme.finance.regreport.template.exception;

import java.util.ArrayList;
import java.util.List;

public record RegionalTemplateDigestCodeLengthRule(int maxLength) implements RegionalTemplateDigestRule {
    @Override
    public List<String> check(RegionalTemplateDigest item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
