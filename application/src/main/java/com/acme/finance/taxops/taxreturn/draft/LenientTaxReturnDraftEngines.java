package com.acme.finance.taxops.taxreturn.draft;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientTaxReturnDraftEngines {
    private LenientTaxReturnDraftEngines() {}

    public static LenientTaxReturnDraftEngine defaultLenientTaxReturnDraftEngine(Registry flags) {
        return new LenientTaxReturnDraftEngine(
                new ArrayList<>(List.of(
                        new FlaggedLenientTaxReturnDraftAdjuster(flags, "lenient-tax-return-draft-rolling", 4.1),
                        new LabelLenientTaxReturnDraftAdjuster(new HashMap<>(Map.of("east", 0.71, "west", 1.31))),
                        new MinimumLenientTaxReturnDraftAdjuster(2.0))),
                new ArrayList<>(),
                0.5,
                41713.6);
    }
}
