package com.acme.finance.taxops.taxlot.review;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class TaxLotTemplateEngines {
    private TaxLotTemplateEngines() {}

    public static TaxLotTemplateEngine defaultTaxLotTemplateEngine(Registry flags) {
        return new TaxLotTemplateEngine(
                new ArrayList<>(List.of(
                        new TieredTaxLotTemplateAdjuster(
                                new ArrayList<>(List.of(2393.0, 6400.0)),
                                new ArrayList<>(List.of(0.85, 0.86))),
                        new FlaggedTaxLotTemplateAdjuster(flags, "tax-lot-template-regional", -4.5),
                        new TaxLotTemplateMarginOffsetAdjuster(1.28),
                        new RoundingTaxLotTemplateAdjuster(0.05))),
                new ArrayList<>(),
                3.9,
                90877.4);
    }
}
