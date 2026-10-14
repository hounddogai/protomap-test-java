package com.acme.finance.leasing.rightofuse.digest;

import com.acme.finance.kit.flags.Registry;

public record FlaggedManualRightOfUseAuditAdjuster(
        Registry flags,
        String flag,
        double percent) implements ManualRightOfUseAuditFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ManualRightOfUseAudit item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
