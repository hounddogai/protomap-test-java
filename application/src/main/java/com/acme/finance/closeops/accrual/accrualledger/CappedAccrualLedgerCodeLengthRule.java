package com.acme.finance.closeops.accrual.accrualledger;

import java.util.ArrayList;
import java.util.List;

public record CappedAccrualLedgerCodeLengthRule(int maxLength) implements CappedAccrualLedgerRule {
    @Override
    public List<String> check(CappedAccrualLedger item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
