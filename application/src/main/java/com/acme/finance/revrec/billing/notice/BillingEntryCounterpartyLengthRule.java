package com.acme.finance.revrec.billing.notice;

import java.util.ArrayList;
import java.util.List;

public record BillingEntryCounterpartyLengthRule(int maxLength) implements BillingEntryRule {
    @Override
    public List<String> check(BillingEntry item) {
        int size = item.getCounterparty().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("counterparty is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
