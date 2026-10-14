package com.acme.finance.credit.creditline.budget;

import java.util.ArrayList;
import java.util.List;

public record PrimaryCreditLineWindowChecksumLengthRule(int maxLength) implements PrimaryCreditLineWindowRule {
    @Override
    public List<String> check(PrimaryCreditLineWindow item) {
        int size = item.getChecksum().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("checksum is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
