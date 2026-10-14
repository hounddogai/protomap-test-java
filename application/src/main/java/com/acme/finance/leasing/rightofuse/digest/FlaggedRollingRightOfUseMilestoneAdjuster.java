package com.acme.finance.leasing.rightofuse.digest;

import com.acme.finance.kit.flags.Registry;

public record FlaggedRollingRightOfUseMilestoneAdjuster(
        Registry flags,
        String flag,
        double percent) implements RollingRightOfUseMilestoneModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(RollingRightOfUseMilestone item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
