package com.acme.finance.regreport.validation.request;

import java.util.ArrayList;
import java.util.List;

public record RollingValidationMappingNotesLengthRule(int maxLength) implements RollingValidationMappingRule {
    @Override
    public List<String> check(RollingValidationMapping item) {
        int size = item.getNotes().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("notes is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
