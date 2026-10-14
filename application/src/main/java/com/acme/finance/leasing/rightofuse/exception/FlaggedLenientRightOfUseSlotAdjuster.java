package com.acme.finance.leasing.rightofuse.exception;

import com.acme.finance.kit.flags.Registry;

public record FlaggedLenientRightOfUseSlotAdjuster(
        Registry flags,
        String flag,
        double percent) implements LenientRightOfUseSlotAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(LenientRightOfUseSlot item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
