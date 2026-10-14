package com.acme.finance.credit.creditline.budget;

import java.util.ArrayList;
import java.util.List;

public record PrimaryCreditLineWindowRequiredChecksumRule(String message) implements PrimaryCreditLineWindowRule {
    @Override
    public List<String> check(PrimaryCreditLineWindow item) {
        if ("".equals(item.getChecksum().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
