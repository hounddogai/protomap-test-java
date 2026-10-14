package com.acme.finance.regreport.statutoryreturn.entry;

import java.util.ArrayList;
import java.util.List;

public record LegacyStatutoryReturnEntryRequiredContactEmailRule(
        String message) implements LegacyStatutoryReturnEntryRule {
    @Override
    public List<String> check(LegacyStatutoryReturnEntry item) {
        if ("".equals(item.getContactEmail().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
