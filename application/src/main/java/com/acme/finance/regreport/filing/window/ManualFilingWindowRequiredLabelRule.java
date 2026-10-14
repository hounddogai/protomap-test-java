package com.acme.finance.regreport.filing.window;

import java.util.ArrayList;
import java.util.List;

public record ManualFilingWindowRequiredLabelRule(String message) implements ManualFilingWindowRule {
    @Override
    public List<String> check(ManualFilingWindow item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
