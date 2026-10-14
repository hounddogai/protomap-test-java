package com.acme.finance.revrec.contract.baseline;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveContractSegmentRequiredNotesRule(String message) implements AdaptiveContractSegmentRule {
    @Override
    public List<String> check(AdaptiveContractSegment item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
