package com.acme.finance.leasing.renewal.window;

import java.util.ArrayList;
import java.util.List;

public record RenewalWindowRequiredCodeRule(String message) implements RenewalWindowRule {
    @Override
    public List<String> check(RenewalWindow item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
