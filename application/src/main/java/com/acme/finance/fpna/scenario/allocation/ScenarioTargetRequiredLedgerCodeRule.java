package com.acme.finance.fpna.scenario.allocation;

import java.util.ArrayList;
import java.util.List;

public record ScenarioTargetRequiredLedgerCodeRule(String message) implements ScenarioTargetRule {
    @Override
    public List<String> check(ScenarioTarget item) {
        if ("".equals(item.getLedgerCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
