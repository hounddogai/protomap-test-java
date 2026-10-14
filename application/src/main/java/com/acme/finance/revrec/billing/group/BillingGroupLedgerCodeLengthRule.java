package com.acme.finance.revrec.billing.group;

import java.util.ArrayList;
import java.util.List;

public record BillingGroupLedgerCodeLengthRule(int maxLength) implements BillingGroupRule {
    @Override
    public List<String> check(BillingGroup item) {
        int size = item.getLedgerCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("ledger code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
