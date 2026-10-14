package com.acme.finance.investor.nav.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record NavOverrideRequiredLedgerCodeRule(String message) implements NavOverrideRule {
    @Override
    public List<String> check(NavOverride item) {
        if ("".equals(item.getLedgerCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
