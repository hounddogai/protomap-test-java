package com.acme.finance.regreport.filing.score;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FilingDraftEngines {
    private FilingDraftEngines() {}

    public static FilingDraftEngine defaultFilingDraftEngine(Registry flags) {
        return new FilingDraftEngine(
                new ArrayList<>(List.of(
                        new FilingDraftApprovalLimitOffsetAdjuster(1.44),
                        new FlaggedFilingDraftAdjuster(flags, "filing-draft-rolling", -5.9),
                        new MinimumFilingDraftAdjuster(20.8),
                        new RegionFilingDraftAdjuster(new HashMap<>(Map.of("south", 0.81))),
                        new RoundingFilingDraftAdjuster(0.1))),
                new ArrayList<>(),
                0.2,
                40079.0);
    }
}
