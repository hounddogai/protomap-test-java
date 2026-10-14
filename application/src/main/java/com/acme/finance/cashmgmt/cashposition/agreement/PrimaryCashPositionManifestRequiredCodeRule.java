package com.acme.finance.cashmgmt.cashposition.agreement;

import java.util.ArrayList;
import java.util.List;

public record PrimaryCashPositionManifestRequiredCodeRule(String message) implements PrimaryCashPositionManifestRule {
    @Override
    public List<String> check(PrimaryCashPositionManifest item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
