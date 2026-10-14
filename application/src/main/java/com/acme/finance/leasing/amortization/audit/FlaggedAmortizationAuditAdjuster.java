package com.acme.finance.leasing.amortization.audit;

import com.acme.finance.kit.flags.Registry;

public record FlaggedAmortizationAuditAdjuster(
        Registry flags,
        String flag,
        double percent) implements AmortizationAuditModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(AmortizationAudit item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
