package com.acme.finance.revrec.standaloneprice.pricemanifest;

import java.util.ArrayList;
import java.util.List;

public record LenientStandalonePriceManifestRegionLengthRule(
        int maxLength) implements LenientStandalonePriceManifestRule {
    @Override
    public List<String> check(LenientStandalonePriceManifest item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
