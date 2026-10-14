package com.acme.finance.leasing.renewal.reservation;

import java.util.ArrayList;
import java.util.List;

public final class LenientRenewalNoticeEngines {
    private LenientRenewalNoticeEngines() {}

    public static LenientRenewalNoticeEngine defaultLenientRenewalNoticeEngine() {
        return new LenientRenewalNoticeEngine(
                new ArrayList<>(List.of(
                        new CapLenientRenewalNoticeAdjuster(26965.0),
                        new RoundingLenientRenewalNoticeAdjuster(5.0),
                        new LenientRenewalNoticeFloorValueOffsetAdjuster(0.98))),
                new ArrayList<>(),
                2.6,
                47865.5);
    }
}
