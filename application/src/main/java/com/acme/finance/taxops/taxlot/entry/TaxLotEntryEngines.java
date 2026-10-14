package com.acme.finance.taxops.taxlot.entry;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class TaxLotEntryEngines {
    private TaxLotEntryEngines() {}

    public static TaxLotEntryEngine defaultTaxLotEntryEngine(Registry flags) {
        return new TaxLotEntryEngine(
                new ArrayList<>(List.of(
                        new TaxLotEntryVersionOffsetAdjuster(0.87),
                        new RoundingTaxLotEntryAdjuster(5.0),
                        new FlaggedTaxLotEntryAdjuster(flags, "tax-lot-entry-scheduled", 5.7))),
                new ArrayList<>(),
                1.0,
                31272.4);
    }
}
