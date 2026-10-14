package com.acme.finance.investor.fund.agreement;

import java.util.ArrayList;
import java.util.List;

public record PendingFundSlotRequiredTimezoneRule(String message) implements PendingFundSlotRule {
    @Override
    public List<String> check(PendingFundSlot item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
