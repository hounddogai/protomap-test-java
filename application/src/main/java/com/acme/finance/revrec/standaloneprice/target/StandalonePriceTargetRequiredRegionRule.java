package com.acme.finance.revrec.standaloneprice.target;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceTargetRequiredRegionRule(String message) implements StandalonePriceTargetRule {
    @Override
    public List<String> check(StandalonePriceTarget item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
