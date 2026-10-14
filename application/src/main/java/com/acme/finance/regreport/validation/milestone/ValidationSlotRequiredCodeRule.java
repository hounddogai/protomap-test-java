package com.acme.finance.regreport.validation.milestone;

import java.util.ArrayList;
import java.util.List;

public record ValidationSlotRequiredCodeRule(String message) implements ValidationSlotRule {
    @Override
    public List<String> check(ValidationSlot item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
