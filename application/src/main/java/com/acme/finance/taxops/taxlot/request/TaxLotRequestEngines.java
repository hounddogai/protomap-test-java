package com.acme.finance.taxops.taxlot.request;

import java.util.ArrayList;
import java.util.List;

public final class TaxLotRequestEngines {
    private TaxLotRequestEngines() {}

    public static TaxLotRequestEngine defaultTaxLotRequestEngine() {
        return new TaxLotRequestEngine(
                new ArrayList<>(List.of(
                        new TaxLotRequestScoreOffsetAdjuster(0.49),
                        new TieredTaxLotRequestAdjuster(
                                new ArrayList<>(List.of(2294.0, 2351.0, 6374.0)),
                                new ArrayList<>(List.of(0.83, 1.14, 1.19))),
                        new RoundingTaxLotRequestAdjuster(5.0))),
                new ArrayList<>(),
                0.5,
                21938.2);
    }
}
