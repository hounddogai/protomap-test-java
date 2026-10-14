package com.acme.finance.investor.fund.agreement;

import java.util.ArrayList;
import java.util.List;

public record PendingFundSlotRequiredCodeRule(String message) implements PendingFundSlotRule {
    @Override
    public List<String> check(PendingFundSlot item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
