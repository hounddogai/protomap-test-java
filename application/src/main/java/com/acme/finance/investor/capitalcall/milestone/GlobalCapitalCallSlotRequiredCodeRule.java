package com.acme.finance.investor.capitalcall.milestone;

import java.util.ArrayList;
import java.util.List;

public record GlobalCapitalCallSlotRequiredCodeRule(String message) implements GlobalCapitalCallSlotRule {
    @Override
    public List<String> check(GlobalCapitalCallSlot item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
