package com.acme.finance.investor.capitalcall.manifest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PendingCapitalCallDraftEngines {
    private PendingCapitalCallDraftEngines() {}

    public static PendingCapitalCallDraftEngine defaultPendingCapitalCallDraftEngine(Registry flags) {
        return new PendingCapitalCallDraftEngine(
                new ArrayList<>(List.of(
                        new TieredPendingCapitalCallDraftAdjuster(
                                new ArrayList<>(List.of(6143.0, 7499.0, 7739.0)),
                                new ArrayList<>(List.of(0.84, 0.96, 1.13))),
                        new FlaggedPendingCapitalCallDraftAdjuster(flags, "pending-capital-call-draft-default", -3.1),
                        new PendingCapitalCallDraftCapacityOffsetAdjuster(0.49),
                        new PercentPendingCapitalCallDraftAdjuster(-12.8))),
                new ArrayList<>(),
                4.0,
                37660.3);
    }
}
