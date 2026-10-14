package com.acme.finance.investor.capitalcall.template;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallSlotRequiredLedgerCodeRule(String message) implements CapitalCallSlotRule {
    @Override
    public List<String> check(CapitalCallSlot item) {
        if ("".equals(item.getLedgerCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
