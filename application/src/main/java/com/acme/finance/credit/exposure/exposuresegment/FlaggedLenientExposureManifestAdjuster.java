package com.acme.finance.credit.exposure.exposuresegment;

import com.acme.finance.kit.flags.Registry;

public record FlaggedLenientExposureManifestAdjuster(
        Registry flags,
        String flag,
        double percent) implements LenientExposureManifestStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(LenientExposureManifest item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
