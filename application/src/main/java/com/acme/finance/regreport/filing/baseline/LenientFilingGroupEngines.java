package com.acme.finance.regreport.filing.baseline;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LenientFilingGroupEngines {
    private LenientFilingGroupEngines() {}

    public static LenientFilingGroupEngine defaultLenientFilingGroupEngine(Registry flags) {
        return new LenientFilingGroupEngine(
                new ArrayList<>(List.of(
                        new FlaggedLenientFilingGroupAdjuster(flags, "lenient-filing-group-weighted", 4.5),
                        new RoundingLenientFilingGroupAdjuster(0.1),
                        new CapLenientFilingGroupAdjuster(25077.0))),
                new ArrayList<>(),
                3.4,
                34832.2);
    }
}
