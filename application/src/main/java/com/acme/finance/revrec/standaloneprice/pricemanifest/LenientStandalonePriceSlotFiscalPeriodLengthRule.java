package com.acme.finance.revrec.standaloneprice.pricemanifest;

import java.util.ArrayList;
import java.util.List;

public record LenientStandalonePriceSlotFiscalPeriodLengthRule(
        int maxLength) implements LenientStandalonePriceSlotRule {
    @Override
    public List<String> check(LenientStandalonePriceSlot item) {
        int size = item.getFiscalPeriod().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("fiscal period is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
