package com.acme.finance.taxops.taxlot.schedule;

import java.util.HashMap;

public final class TaxLotSchedules {
    private TaxLotSchedules() {}

    /** Starts a tax lot schedule in status proposed. */
    public static TaxLotSchedule newTaxLotSchedule(String code, String label) {
        return new TaxLotSchedule(
                code,
                label,
                0.0,
                "",
                new HashMap<>(),
                false,
                0,
                0.0,
                "",
                TaxLotScheduleStatus.PROPOSED);
    }
}
