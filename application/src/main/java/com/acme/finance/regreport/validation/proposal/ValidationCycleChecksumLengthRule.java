package com.acme.finance.regreport.validation.proposal;

import java.util.ArrayList;
import java.util.List;

public record ValidationCycleChecksumLengthRule(int maxLength) implements ValidationCycleRule {
    @Override
    public List<String> check(ValidationCycle item) {
        int size = item.getChecksum().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("checksum is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
