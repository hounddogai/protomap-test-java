package com.acme.finance.regreport.template.exception;

import java.util.ArrayList;
import java.util.List;

public record RegionalTemplateDigestRegionLengthRule(int maxLength) implements RegionalTemplateDigestRule {
    @Override
    public List<String> check(RegionalTemplateDigest item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
