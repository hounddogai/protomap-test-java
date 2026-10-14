package com.acme.finance.revrec.contract.baseline;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveContractSegmentRequiredCodeRule(String message) implements AdaptiveContractSegmentRule {
    @Override
    public List<String> check(AdaptiveContractSegment item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
