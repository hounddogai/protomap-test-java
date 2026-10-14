package com.acme.finance.taxops.taxlot.preference;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduledTaxLotAuditAdjuster(double step) implements ScheduledTaxLotAuditModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduledTaxLotAudit item, double value) {
        return Numbers.roundTo(value, step);
    }
}
