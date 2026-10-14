package com.acme.finance.revrec.contract.baseline;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveContractSegmentRequiredLabelRule(String message) implements AdaptiveContractSegmentRule {
    @Override
    public List<String> check(AdaptiveContractSegment item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
