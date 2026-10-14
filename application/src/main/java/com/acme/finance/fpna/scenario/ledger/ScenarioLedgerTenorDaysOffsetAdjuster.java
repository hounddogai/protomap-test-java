package com.acme.finance.fpna.scenario.ledger;

public record ScenarioLedgerTenorDaysOffsetAdjuster(double weight) implements ScenarioLedgerModifier {
    @Override
    public String describe() {
        return String.format("plus tenor days times %s", weight);
    }

    @Override
    public double adjust(ScenarioLedger item, double value) {
        return value + (double) item.getTenorDays() * weight;
    }
}
