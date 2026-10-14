package com.acme.finance.taxops.withholding.ledger;

import java.util.ArrayList;
import java.util.List;

public record SeasonalWithholdingSnapshotRequiredTitleRule(String message) implements SeasonalWithholdingSnapshotRule {
    @Override
    public List<String> check(SeasonalWithholdingSnapshot item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
