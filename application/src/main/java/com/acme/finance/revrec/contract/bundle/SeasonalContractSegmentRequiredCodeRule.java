package com.acme.finance.revrec.contract.bundle;

import java.util.ArrayList;
import java.util.List;

public record SeasonalContractSegmentRequiredCodeRule(String message) implements SeasonalContractSegmentRule {
    @Override
    public List<String> check(SeasonalContractSegment item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
