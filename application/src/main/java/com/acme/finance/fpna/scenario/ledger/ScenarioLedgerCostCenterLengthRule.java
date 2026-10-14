package com.acme.finance.fpna.scenario.ledger;

import java.util.ArrayList;
import java.util.List;

public record ScenarioLedgerCostCenterLengthRule(int maxLength) implements ScenarioLedgerRule {
    @Override
    public List<String> check(ScenarioLedger item) {
        int size = item.getCostCenter().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("cost center is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
