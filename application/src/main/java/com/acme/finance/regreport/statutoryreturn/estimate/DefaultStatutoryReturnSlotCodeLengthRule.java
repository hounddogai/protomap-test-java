package com.acme.finance.regreport.statutoryreturn.estimate;

import java.util.ArrayList;
import java.util.List;

public record DefaultStatutoryReturnSlotCodeLengthRule(int maxLength) implements DefaultStatutoryReturnSlotRule {
    @Override
    public List<String> check(DefaultStatutoryReturnSlot item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
