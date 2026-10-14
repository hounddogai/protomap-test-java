package com.acme.finance.fpna.planversion.ledger;

public record StrictPlanVersionLedgerPriorityOffsetAdjuster(double weight) implements StrictPlanVersionLedgerModifier {
    @Override
    public String describe() {
        return String.format("plus priority times %s", weight);
    }

    @Override
    public double adjust(StrictPlanVersionLedger item, double value) {
        return value + (double) item.getPriority() * weight;
    }
}
