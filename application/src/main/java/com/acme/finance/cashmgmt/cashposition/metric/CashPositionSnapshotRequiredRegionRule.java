package com.acme.finance.cashmgmt.cashposition.metric;

import java.util.ArrayList;
import java.util.List;

public record CashPositionSnapshotRequiredRegionRule(String message) implements CashPositionSnapshotRule {
    @Override
    public List<String> check(CashPositionSnapshot item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
