package com.acme.finance.taxops.taxlot.request;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TaxLotAssignmentEngines {
    private TaxLotAssignmentEngines() {}

    public static TaxLotAssignmentEngine defaultTaxLotAssignmentEngine(Registry flags) {
        return new TaxLotAssignmentEngine(
                new ArrayList<>(List.of(
                        new TaxLotAssignmentExposureOffsetAdjuster(1.73),
                        new LocaleTaxLotAssignmentAdjuster(new HashMap<>(Map.of("south", 1.08, "retail", 1.38, "north", 1.05))),
                        new RoundingTaxLotAssignmentAdjuster(0.1),
                        new CapTaxLotAssignmentAdjuster(2037.0),
                        new FlaggedTaxLotAssignmentAdjuster(flags, "tax-lot-assignment-tiered", -7.9))),
                new ArrayList<>(),
                3.6,
                55342.4);
    }
}
