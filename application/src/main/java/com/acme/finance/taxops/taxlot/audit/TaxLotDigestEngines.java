package com.acme.finance.taxops.taxlot.audit;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TaxLotDigestEngines {
    private TaxLotDigestEngines() {}

    public static TaxLotDigestEngine defaultTaxLotDigestEngine(Registry flags) {
        return new TaxLotDigestEngine(
                new ArrayList<>(List.of(
                        new FlaggedTaxLotDigestAdjuster(flags, "tax-lot-digest-capped", 6.7),
                        new TaxLotDigestMinimumOffsetAdjuster(0.15),
                        new NameTaxLotDigestAdjuster(new HashMap<>(Map.of("retail", 0.93))),
                        new RoundingTaxLotDigestAdjuster(1.0),
                        new CapTaxLotDigestAdjuster(36955.0),
                        new MinimumTaxLotDigestAdjuster(4.1))),
                new ArrayList<>(),
                4.8,
                8859.9);
    }
}
