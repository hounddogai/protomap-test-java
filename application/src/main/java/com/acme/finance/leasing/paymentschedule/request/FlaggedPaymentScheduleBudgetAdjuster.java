package com.acme.finance.leasing.paymentschedule.request;

import com.acme.finance.kit.flags.Registry;

public record FlaggedPaymentScheduleBudgetAdjuster(
        Registry flags,
        String flag,
        double percent) implements PaymentScheduleBudgetAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(PaymentScheduleBudget item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
