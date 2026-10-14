package com.acme.finance.regreport.validation.milestone;

import java.util.ArrayList;
import java.util.List;

public record ValidationSlotRequiredNameRule(String message) implements ValidationSlotRule {
    @Override
    public List<String> check(ValidationSlot item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
