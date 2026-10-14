package com.acme.finance.credit.creditline.quota;

import java.util.ArrayList;
import java.util.List;

public record PendingCreditLineSlotRequiredTitleRule(String message) implements PendingCreditLineSlotRule {
    @Override
    public List<String> check(PendingCreditLineSlot item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
