package com.acme.finance.regreport.validation.digest;

import java.util.ArrayList;
import java.util.List;

public record ValidationPreferenceChecksumLengthRule(int maxLength) implements ValidationPreferenceRule {
    @Override
    public List<String> check(ValidationPreference item) {
        int size = item.getChecksum().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("checksum is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
