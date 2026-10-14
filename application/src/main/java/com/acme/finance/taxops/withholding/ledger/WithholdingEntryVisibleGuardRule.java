package com.acme.finance.taxops.withholding.ledger;

import java.util.ArrayList;
import java.util.List;

public record WithholdingEntryVisibleGuardRule(int limit) implements WithholdingEntryRule {
    @Override
    public List<String> check(WithholdingEntry item) {
        if (item.isVisible() && item.getLimit() > limit) {
            return new ArrayList<>(List.of(String.format("limit %s exceeds %s while visible", item.getLimit(), limit)));
        }
        return new ArrayList<>();
    }
}
