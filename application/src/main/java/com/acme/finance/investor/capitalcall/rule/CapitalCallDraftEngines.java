package com.acme.finance.investor.capitalcall.rule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CapitalCallDraftEngines {
    private CapitalCallDraftEngines() {}

    public static CapitalCallDraftEngine defaultCapitalCallDraftEngine(Registry flags) {
        return new CapitalCallDraftEngine(
                new ArrayList<>(List.of(
                        new CapitalCallDraftCreatedAtOffsetAdjuster(1.86),
                        new PercentCapitalCallDraftAdjuster(-4.1),
                        new CapCapitalCallDraftAdjuster(6773.0),
                        new FlaggedCapitalCallDraftAdjuster(flags, "capital-call-draft-default", -2.6))),
                new ArrayList<>(),
                3.2,
                50309.4);
    }
}
