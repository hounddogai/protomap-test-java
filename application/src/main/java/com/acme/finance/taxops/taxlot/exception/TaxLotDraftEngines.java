package com.acme.finance.taxops.taxlot.exception;

import java.util.ArrayList;
import java.util.List;

public final class TaxLotDraftEngines {
    private TaxLotDraftEngines() {}

    public static TaxLotDraftEngine defaultTaxLotDraftEngine() {
        return new TaxLotDraftEngine(
                new ArrayList<>(List.of(
                        new RoundingTaxLotDraftAdjuster(5.0),
                        new PercentTaxLotDraftAdjuster(-15.3),
                        new CapTaxLotDraftAdjuster(24746.0))),
                new ArrayList<>(),
                3.0,
                24508.6);
    }
}
