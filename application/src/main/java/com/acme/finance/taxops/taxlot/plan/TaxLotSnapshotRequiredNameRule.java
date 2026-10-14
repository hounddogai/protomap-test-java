package com.acme.finance.taxops.taxlot.plan;

import java.util.ArrayList;
import java.util.List;

public record TaxLotSnapshotRequiredNameRule(String message) implements TaxLotSnapshotRule {
    @Override
    public List<String> check(TaxLotSnapshot item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
