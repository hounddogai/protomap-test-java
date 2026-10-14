package com.acme.finance.spendctl.receipt.rollingreceiptquota;

import com.acme.finance.kit.flags.Registry;

public record FlaggedFallbackReceiptQuotaAdjuster(
        Registry flags,
        String flag,
        double percent) implements FallbackReceiptQuotaAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(FallbackReceiptQuota item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
