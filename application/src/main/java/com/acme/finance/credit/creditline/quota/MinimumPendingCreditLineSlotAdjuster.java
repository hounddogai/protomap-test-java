package com.acme.finance.credit.creditline.quota;

public record MinimumPendingCreditLineSlotAdjuster(double minimum) implements PendingCreditLineSlotAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PendingCreditLineSlot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
