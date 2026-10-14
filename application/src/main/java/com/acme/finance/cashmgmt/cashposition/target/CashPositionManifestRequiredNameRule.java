package com.acme.finance.cashmgmt.cashposition.target;

import java.util.ArrayList;
import java.util.List;

public record CashPositionManifestRequiredNameRule(String message) implements CashPositionManifestRule {
    @Override
    public List<String> check(CashPositionManifest item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
