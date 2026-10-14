package com.acme.finance.regreport.validation.budget;

import java.util.ArrayList;
import java.util.List;

public record ManualValidationSlotSourceLengthRule(int maxLength) implements ManualValidationSlotRule {
    @Override
    public List<String> check(ManualValidationSlot item) {
        int size = item.getSource().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("source is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
