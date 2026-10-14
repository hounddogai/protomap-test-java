package com.acme.finance.regreport.validation.group;

import java.util.ArrayList;
import java.util.List;

public record ValidationRuleChecksumLengthRule(int maxLength) implements ValidationRuleRule {
    @Override
    public List<String> check(ValidationRule item) {
        int size = item.getChecksum().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("checksum is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
