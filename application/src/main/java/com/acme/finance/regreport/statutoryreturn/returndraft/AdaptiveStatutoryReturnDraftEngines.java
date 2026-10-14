package com.acme.finance.regreport.statutoryreturn.returndraft;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class AdaptiveStatutoryReturnDraftEngines {
    private AdaptiveStatutoryReturnDraftEngines() {}

    public static AdaptiveStatutoryReturnDraftEngine defaultAdaptiveStatutoryReturnDraftEngine(Registry flags) {
        return new AdaptiveStatutoryReturnDraftEngine(
                new ArrayList<>(List.of(
                        new RoundingAdaptiveStatutoryReturnDraftAdjuster(1.0),
                        new TieredAdaptiveStatutoryReturnDraftAdjuster(
                                new ArrayList<>(List.of(1056.0, 5006.0)),
                                new ArrayList<>(List.of(1.13, 1.08))),
                        new AdaptiveStatutoryReturnDraftRetriesOffsetAdjuster(1.07),
                        new FlaggedAdaptiveStatutoryReturnDraftAdjuster(flags, "adaptive-statutory-return-draft-adaptive", 6.1))),
                new ArrayList<>(),
                4.5,
                49061.8);
    }
}
