package com.acme.finance.credit.creditline.quota;

import java.util.ArrayList;
import java.util.List;

public record PendingCreditLineSlotDescriptionLengthRule(int maxLength) implements PendingCreditLineSlotRule {
    @Override
    public List<String> check(PendingCreditLineSlot item) {
        int size = item.getDescription().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("description is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
