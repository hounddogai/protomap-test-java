package com.acme.finance.taxops.filing.segment;

import java.util.ArrayList;
import java.util.List;

public record FilingProfileCodeLengthRule(int maxLength) implements FilingProfileRule {
    @Override
    public List<String> check(FilingProfile item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
