package com.acme.finance.regreport.validation.segment;

import java.util.ArrayList;
import java.util.List;

public record ValidationBaselineChecksumLengthRule(int maxLength) implements ValidationBaselineRule {
    @Override
    public List<String> check(ValidationBaseline item) {
        int size = item.getChecksum().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("checksum is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
