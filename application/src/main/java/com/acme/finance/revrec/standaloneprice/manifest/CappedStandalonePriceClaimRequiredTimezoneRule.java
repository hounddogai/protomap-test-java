package com.acme.finance.revrec.standaloneprice.manifest;

import java.util.ArrayList;
import java.util.List;

public record CappedStandalonePriceClaimRequiredTimezoneRule(String message) implements CappedStandalonePriceClaimRule {
    @Override
    public List<String> check(CappedStandalonePriceClaim item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
