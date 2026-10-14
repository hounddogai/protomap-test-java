package com.acme.finance.revrec.standaloneprice.digest;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceSnapshotRequiredLabelRule(String message) implements StandalonePriceSnapshotRule {
    @Override
    public List<String> check(StandalonePriceSnapshot item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
