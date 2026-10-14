package com.acme.finance.taxops.taxlot.group;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTaxLotAuditAdjuster(double step) implements TaxLotAuditModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TaxLotAudit item, double value) {
        return Numbers.roundTo(value, step);
    }
}
