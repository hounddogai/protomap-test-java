package com.acme.finance.regreport.statutoryreturn.metric;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnSlotRequiredNotesRule(String message) implements StatutoryReturnSlotRule {
    @Override
    public List<String> check(StatutoryReturnSlot item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
