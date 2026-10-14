package com.acme.finance.regreport.statutoryreturn.assignment;

import java.util.ArrayList;

public final class SeasonalStatutoryReturnLedgers {
    private SeasonalStatutoryReturnLedgers() {}

    /** Starts a seasonal statutory return ledger in status planned. */
    public static SeasonalStatutoryReturnLedger newSeasonalStatutoryReturnLedger(String code, String label) {
        return new SeasonalStatutoryReturnLedger(
                code,
                label,
                0.0,
                "",
                0,
                "",
                "",
                "",
                "",
                false,
                new ArrayList<>(),
                SeasonalStatutoryReturnLedgerStatus.PLANNED);
    }
}
