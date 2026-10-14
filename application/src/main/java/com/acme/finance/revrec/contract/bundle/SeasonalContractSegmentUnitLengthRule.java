package com.acme.finance.revrec.contract.bundle;

import java.util.ArrayList;
import java.util.List;

public record SeasonalContractSegmentUnitLengthRule(int maxLength) implements SeasonalContractSegmentRule {
    @Override
    public List<String> check(SeasonalContractSegment item) {
        int size = item.getUnit().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("unit is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
