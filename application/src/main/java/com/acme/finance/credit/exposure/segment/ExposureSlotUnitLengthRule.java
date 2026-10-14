package com.acme.finance.credit.exposure.segment;

import java.util.ArrayList;
import java.util.List;

public record ExposureSlotUnitLengthRule(int maxLength) implements ExposureSlotRule {
    @Override
    public List<String> check(ExposureSlot item) {
        int size = item.getUnit().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("unit is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
