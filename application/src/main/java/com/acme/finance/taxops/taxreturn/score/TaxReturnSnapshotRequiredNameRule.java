package com.acme.finance.taxops.taxreturn.score;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnSnapshotRequiredNameRule(String message) implements TaxReturnSnapshotRule {
    @Override
    public List<String> check(TaxReturnSnapshot item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
