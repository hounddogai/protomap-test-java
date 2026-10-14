package com.acme.finance.regreport.template.policy;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingTemplateDraftEngines {
    private PendingTemplateDraftEngines() {}

    public static PendingTemplateDraftEngine defaultPendingTemplateDraftEngine(Registry flags) {
        return new PendingTemplateDraftEngine(
                new ArrayList<>(List.of(
                        new MinimumPendingTemplateDraftAdjuster(43.2),
                        new PercentPendingTemplateDraftAdjuster(-14.0),
                        new TieredPendingTemplateDraftAdjuster(
                                new ArrayList<>(List.of(5885.0, 7667.0)),
                                new ArrayList<>(List.of(0.95, 0.92))),
                        new CapPendingTemplateDraftAdjuster(23294.0),
                        new ChannelPendingTemplateDraftAdjuster(
                                new HashMap<>(Map.of("west", 1.14, "central", 0.95, "retail", 0.82))),
                        new FlaggedPendingTemplateDraftAdjuster(flags, "pending-template-draft-manual", -8.9))),
                new ArrayList<>(),
                3.7,
                55189.9);
    }
}
