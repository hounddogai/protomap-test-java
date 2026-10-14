package com.acme.finance.fpna.variance.preference;

import java.util.ArrayList;
import java.util.List;

public record RegionalVarianceSlotNameLengthRule(int maxLength) implements RegionalVarianceSlotRule {
    @Override
    public List<String> check(RegionalVarianceSlot item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
