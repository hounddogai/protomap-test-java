package com.acme.finance.revrec.standaloneprice.bundle;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceBundleArchivedGuardRule(int limit) implements StandalonePriceBundleRule {
    @Override
    public List<String> check(StandalonePriceBundle item) {
        if (item.isArchived() && item.getCapacity() > limit) {
            return new ArrayList<>(List.of(
                    String.format("capacity %s exceeds %s while archived", item.getCapacity(), limit)));
        }
        return new ArrayList<>();
    }
}
