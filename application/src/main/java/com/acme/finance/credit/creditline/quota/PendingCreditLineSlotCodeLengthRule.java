package com.acme.finance.credit.creditline.quota;

import java.util.ArrayList;
import java.util.List;

public record PendingCreditLineSlotCodeLengthRule(int maxLength) implements PendingCreditLineSlotRule {
    @Override
    public List<String> check(PendingCreditLineSlot item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
