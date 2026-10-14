package com.acme.finance.regreport.filing.template;

import java.util.ArrayList;
import java.util.List;

public record FilingTemplateChecksumLengthRule(int maxLength) implements FilingTemplateRule {
    @Override
    public List<String> check(FilingTemplate item) {
        int size = item.getChecksum().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("checksum is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
