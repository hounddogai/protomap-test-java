package com.acme.finance.taxops.withholding.ledger;

import java.util.ArrayList;
import java.util.List;

public record WithholdingLedgerRequiredLabelRule(String message) implements WithholdingLedgerRule {
    @Override
    public List<String> check(WithholdingLedger item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
