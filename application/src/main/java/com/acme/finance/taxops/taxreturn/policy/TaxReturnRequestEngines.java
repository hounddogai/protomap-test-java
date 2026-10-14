package com.acme.finance.taxops.taxreturn.policy;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class TaxReturnRequestEngines {
    private TaxReturnRequestEngines() {}

    public static TaxReturnRequestEngine defaultTaxReturnRequestEngine(Registry flags) {
        return new TaxReturnRequestEngine(
                new ArrayList<>(List.of(
                        new PercentTaxReturnRequestAdjuster(21.2),
                        new FlaggedTaxReturnRequestAdjuster(flags, "tax-return-request-manual", -8.3),
                        new MinimumTaxReturnRequestAdjuster(16.5))),
                new ArrayList<>(),
                2.0,
                56004.9);
    }
}
