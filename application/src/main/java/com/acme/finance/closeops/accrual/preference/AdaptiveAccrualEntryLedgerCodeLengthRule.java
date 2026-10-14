package com.acme.finance.closeops.accrual.preference;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveAccrualEntryLedgerCodeLengthRule(int maxLength) implements AdaptiveAccrualEntryRule {
    @Override
    public List<String> check(AdaptiveAccrualEntry item) {
        int size = item.getLedgerCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("ledger code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
