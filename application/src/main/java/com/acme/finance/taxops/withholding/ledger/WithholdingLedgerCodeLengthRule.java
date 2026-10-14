package com.acme.finance.taxops.withholding.ledger;

import java.util.ArrayList;
import java.util.List;

public record WithholdingLedgerCodeLengthRule(int maxLength) implements WithholdingLedgerRule {
    @Override
    public List<String> check(WithholdingLedger item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
