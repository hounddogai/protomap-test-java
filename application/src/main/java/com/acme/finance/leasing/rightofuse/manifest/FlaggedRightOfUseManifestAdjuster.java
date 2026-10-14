package com.acme.finance.leasing.rightofuse.manifest;

import com.acme.finance.kit.flags.Registry;

public record FlaggedRightOfUseManifestAdjuster(
        Registry flags,
        String flag,
        double percent) implements RightOfUseManifestStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(RightOfUseManifest item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
