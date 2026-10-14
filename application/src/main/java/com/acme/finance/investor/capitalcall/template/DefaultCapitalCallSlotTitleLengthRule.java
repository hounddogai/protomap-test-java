package com.acme.finance.investor.capitalcall.template;

import java.util.ArrayList;
import java.util.List;

public record DefaultCapitalCallSlotTitleLengthRule(int maxLength) implements DefaultCapitalCallSlotRule {
    @Override
    public List<String> check(DefaultCapitalCallSlot item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
