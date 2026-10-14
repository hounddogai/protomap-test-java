package com.acme.finance.taxops.withholding.template;

import java.util.ArrayList;
import java.util.List;

public record FallbackWithholdingSlotRequiredTitleRule(String message) implements FallbackWithholdingSlotRule {
    @Override
    public List<String> check(FallbackWithholdingSlot item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
