package com.acme.finance.cashmgmt.sweep.sweepnotice;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class SweepAgreementEngines {
    private SweepAgreementEngines() {}

    public static SweepAgreementEngine defaultSweepAgreementEngine(Registry flags) {
        return new SweepAgreementEngine(
                new ArrayList<>(List.of(
                        new RoundingSweepAgreementAdjuster(5.0),
                        new TieredSweepAgreementAdjuster(
                                new ArrayList<>(List.of(3308.0, 4137.0, 6785.0)),
                                new ArrayList<>(List.of(0.93, 1.1, 1.09))),
                        new CapSweepAgreementAdjuster(11302.0),
                        new FlaggedSweepAgreementAdjuster(flags, "sweep-agreement-pending", -8.2))),
                new ArrayList<>(),
                2.6,
                20033.4);
    }
}
