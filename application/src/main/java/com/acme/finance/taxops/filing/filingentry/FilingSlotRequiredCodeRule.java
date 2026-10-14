package com.acme.finance.taxops.filing.filingentry;

import java.util.ArrayList;
import java.util.List;

public record FilingSlotRequiredCodeRule(String message) implements FilingSlotRule {
    @Override
    public List<String> check(FilingSlot item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
