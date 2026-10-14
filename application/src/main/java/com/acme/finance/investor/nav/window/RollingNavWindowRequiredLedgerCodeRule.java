package com.acme.finance.investor.nav.window;

import java.util.ArrayList;
import java.util.List;

public record RollingNavWindowRequiredLedgerCodeRule(String message) implements RollingNavWindowRule {
    @Override
    public List<String> check(RollingNavWindow item) {
        if ("".equals(item.getLedgerCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
