package com.acme.finance.closeops.reconciliation.reconciliationaudit;

public record ReconciliationPolicyPrincipalOffsetAdjuster(double weight) implements ReconciliationPolicyFactor {
    @Override
    public String describe() {
        return String.format("plus principal times %s", weight);
    }

    @Override
    public double adjust(ReconciliationPolicy item, double value) {
        return value + item.getPrincipal() * weight;
    }
}
