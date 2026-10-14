package com.acme.finance.cashmgmt.cashposition.positionquota;

import java.util.ArrayList;
import java.util.List;

public record TieredCashPositionManifestRequiredLabelRule(String message) implements TieredCashPositionManifestRule {
    @Override
    public List<String> check(TieredCashPositionManifest item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
