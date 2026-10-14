package com.acme.finance.regreport.filing.window;

import java.util.ArrayList;
import java.util.List;

public record ManualFilingWindowRequiredCodeRule(String message) implements ManualFilingWindowRule {
    @Override
    public List<String> check(ManualFilingWindow item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
