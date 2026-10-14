package com.acme.finance.taxops.withholding.template;

import java.util.ArrayList;
import java.util.List;

public record FallbackWithholdingSlotRequiredCodeRule(String message) implements FallbackWithholdingSlotRule {
    @Override
    public List<String> check(FallbackWithholdingSlot item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
