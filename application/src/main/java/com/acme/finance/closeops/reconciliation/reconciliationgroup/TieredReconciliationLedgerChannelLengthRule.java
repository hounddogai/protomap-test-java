package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import java.util.ArrayList;
import java.util.List;

public record TieredReconciliationLedgerChannelLengthRule(int maxLength) implements TieredReconciliationLedgerRule {
    @Override
    public List<String> check(TieredReconciliationLedger item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
