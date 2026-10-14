package com.acme.finance.taxops.taxreturn.assignment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TaxReturnAgreementEngines {
    private TaxReturnAgreementEngines() {}

    public static TaxReturnAgreementEngine defaultTaxReturnAgreementEngine(Registry flags) {
        return new TaxReturnAgreementEngine(
                new ArrayList<>(List.of(
                        new CategoryTaxReturnAgreementAdjuster(
                                new HashMap<>(Map.of("retail", 0.84, "south", 1.3, "online", 0.99))),
                        new TieredTaxReturnAgreementAdjuster(
                                new ArrayList<>(List.of(2988.0, 7067.0, 8967.0)),
                                new ArrayList<>(List.of(0.91, 0.93, 1.06))),
                        new FlaggedTaxReturnAgreementAdjuster(flags, "tax-return-agreement-manual", 2.3),
                        new TaxReturnAgreementMarginOffsetAdjuster(1.8),
                        new CapTaxReturnAgreementAdjuster(33344.0))),
                new ArrayList<>(),
                2.9,
                89151.6);
    }
}
