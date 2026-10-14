package com.acme.finance.revrec.standaloneprice.digest;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceSnapshotLabelLengthRule(int maxLength) implements StandalonePriceSnapshotRule {
    @Override
    public List<String> check(StandalonePriceSnapshot item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
