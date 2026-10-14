package com.acme.finance.regreport.filing.audit;

public record MinimumFilingAuditAdjuster(double minimum) implements FilingAuditAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FilingAudit item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
