package com.acme.finance.investor.nav.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record NavWindowRequiredCodeRule(String message) implements NavWindowRule {
    @Override
    public List<String> check(NavWindow item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
