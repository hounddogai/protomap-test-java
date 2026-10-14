package com.acme.finance.regreport.template.manifest;

import java.util.ArrayList;
import java.util.List;

public record RegionalTemplateTierEntityCodeLengthRule(int maxLength) implements RegionalTemplateTierRule {
    @Override
    public List<String> check(RegionalTemplateTier item) {
        int size = item.getEntityCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("entity code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
