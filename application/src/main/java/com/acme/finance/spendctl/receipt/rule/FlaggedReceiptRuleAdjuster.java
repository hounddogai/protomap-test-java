package com.acme.finance.spendctl.receipt.rule;

import com.acme.finance.kit.flags.Registry;

public record FlaggedReceiptRuleAdjuster(Registry flags, String flag, double percent) implements ReceiptRuleModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ReceiptRule item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
