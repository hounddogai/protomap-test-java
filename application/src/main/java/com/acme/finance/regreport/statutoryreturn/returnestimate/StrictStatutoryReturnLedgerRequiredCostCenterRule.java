package com.acme.finance.regreport.statutoryreturn.returnestimate;

import java.util.ArrayList;
import java.util.List;

public record StrictStatutoryReturnLedgerRequiredCostCenterRule(
        String message) implements StrictStatutoryReturnLedgerRule {
    @Override
    public List<String> check(StrictStatutoryReturnLedger item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
