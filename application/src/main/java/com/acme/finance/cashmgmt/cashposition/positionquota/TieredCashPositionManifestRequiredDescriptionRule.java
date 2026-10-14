package com.acme.finance.cashmgmt.cashposition.positionquota;

import java.util.ArrayList;
import java.util.List;

public record TieredCashPositionManifestRequiredDescriptionRule(
        String message) implements TieredCashPositionManifestRule {
    @Override
    public List<String> check(TieredCashPositionManifest item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
