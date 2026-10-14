package com.acme.finance.investor.fund.proposal;

import java.util.ArrayList;
import java.util.List;

public record GlobalFundSlotRequiredNotesRule(String message) implements GlobalFundSlotRule {
    @Override
    public List<String> check(GlobalFundSlot item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
