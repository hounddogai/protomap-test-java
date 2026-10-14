package com.acme.finance.fpna.planversion.variance;

public record PlanVersionLedgerCreatedAtOffsetAdjuster(double weight) implements PlanVersionLedgerFactor {
    @Override
    public String describe() {
        return String.format("plus created at times %s", weight);
    }

    @Override
    public double adjust(PlanVersionLedger item, double value) {
        return value + (double) item.getCreatedAt() * weight;
    }
}
