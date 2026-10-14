package com.acme.finance.taxops.taxlot.lotplan;

import java.util.ArrayList;
import java.util.List;

public final class TaxLotScoreEngines {
    private TaxLotScoreEngines() {}

    public static TaxLotScoreEngine defaultTaxLotScoreEngine() {
        return new TaxLotScoreEngine(
                new ArrayList<>(List.of(
                        new TaxLotScoreCeilingOffsetAdjuster(1.16),
                        new CapTaxLotScoreAdjuster(46775.0),
                        new MinimumTaxLotScoreAdjuster(5.6))),
                new ArrayList<>(),
                1.7,
                95755.2);
    }
}
