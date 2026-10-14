package com.acme.finance.regreport.template.manifest;

import java.util.ArrayList;
import java.util.List;

public record RegionalTemplateTierNameLengthRule(int maxLength) implements RegionalTemplateTierRule {
    @Override
    public List<String> check(RegionalTemplateTier item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
