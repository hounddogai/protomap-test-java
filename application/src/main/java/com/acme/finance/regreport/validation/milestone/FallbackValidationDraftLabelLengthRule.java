package com.acme.finance.regreport.validation.milestone;

import java.util.ArrayList;
import java.util.List;

public record FallbackValidationDraftLabelLengthRule(int maxLength) implements FallbackValidationDraftRule {
    @Override
    public List<String> check(FallbackValidationDraft item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
