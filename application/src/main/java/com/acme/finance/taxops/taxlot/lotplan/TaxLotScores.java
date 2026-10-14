package com.acme.finance.taxops.taxlot.lotplan;

import java.util.ArrayList;

public final class TaxLotScores {
    private TaxLotScores() {}

    /** Starts a tax lot score in status idle. */
    public static TaxLotScore newTaxLotScore(String code, String label) {
        return new TaxLotScore(code, label, new ArrayList<>(), 0.0, 0, 0, 0.0, "", 0.0, TaxLotScoreStatus.IDLE);
    }
}
