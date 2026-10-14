package com.acme.finance.investor.capitalcall.template;

import java.util.ArrayList;
import java.util.List;

public record DefaultCapitalCallSlotRequiredTitleRule(String message) implements DefaultCapitalCallSlotRule {
    @Override
    public List<String> check(DefaultCapitalCallSlot item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
