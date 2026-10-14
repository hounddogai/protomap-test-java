package com.acme.finance.taxops.withholding.withholdingrule;

import java.util.ArrayList;
import java.util.List;

public record LenientWithholdingSlotNotesLengthRule(int maxLength) implements LenientWithholdingSlotRule {
    @Override
    public List<String> check(LenientWithholdingSlot item) {
        int size = item.getNotes().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("notes is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
