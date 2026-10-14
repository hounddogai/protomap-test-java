package com.acme.finance.regreport.filing.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record FilingWindowRequiredEntityCodeRule(String message) implements FilingWindowRule {
    @Override
    public List<String> check(FilingWindow item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
