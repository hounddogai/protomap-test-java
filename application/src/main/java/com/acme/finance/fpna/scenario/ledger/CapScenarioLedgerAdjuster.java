package com.acme.finance.fpna.scenario.ledger;

public record CapScenarioLedgerAdjuster(double cap) implements ScenarioLedgerModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScenarioLedger item, double value) {
        return Math.min(value, cap);
    }
}
