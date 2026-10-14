package com.acme.finance.cashmgmt.cashposition.metric;

import java.util.ArrayList;
import java.util.List;

public record CashPositionSnapshotRegionLengthRule(int maxLength) implements CashPositionSnapshotRule {
    @Override
    public List<String> check(CashPositionSnapshot item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
