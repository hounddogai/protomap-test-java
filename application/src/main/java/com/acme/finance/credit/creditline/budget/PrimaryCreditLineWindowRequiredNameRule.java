package com.acme.finance.credit.creditline.budget;

import java.util.ArrayList;
import java.util.List;

public record PrimaryCreditLineWindowRequiredNameRule(String message) implements PrimaryCreditLineWindowRule {
    @Override
    public List<String> check(PrimaryCreditLineWindow item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
