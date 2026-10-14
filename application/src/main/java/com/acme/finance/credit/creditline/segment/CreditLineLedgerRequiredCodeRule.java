package com.acme.finance.credit.creditline.segment;

import java.util.ArrayList;
import java.util.List;

public record CreditLineLedgerRequiredCodeRule(String message) implements CreditLineLedgerRule {
    @Override
    public List<String> check(CreditLineLedger item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
