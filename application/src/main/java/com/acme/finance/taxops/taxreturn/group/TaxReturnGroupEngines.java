package com.acme.finance.taxops.taxreturn.group;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class TaxReturnGroupEngines {
    private TaxReturnGroupEngines() {}

    public static TaxReturnGroupEngine defaultTaxReturnGroupEngine(Registry flags) {
        return new TaxReturnGroupEngine(
                new ArrayList<>(List.of(
                        new TaxReturnGroupEndsAtOffsetAdjuster(1.63),
                        new FlaggedTaxReturnGroupAdjuster(flags, "tax-return-group-default", 2.3),
                        new PercentTaxReturnGroupAdjuster(-16.0),
                        new TieredTaxReturnGroupAdjuster(
                                new ArrayList<>(List.of(2419.0, 4143.0)),
                                new ArrayList<>(List.of(1.06, 1.04))))),
                new ArrayList<>(),
                0.2,
                43612.4);
    }
}
