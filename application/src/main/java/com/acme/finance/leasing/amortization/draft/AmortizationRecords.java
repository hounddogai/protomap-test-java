package com.acme.finance.leasing.amortization.draft;

import java.util.ArrayList;

public final class AmortizationRecords {
    private AmortizationRecords() {}

    /** Starts a amortization record in status proposed. */
    public static AmortizationRecord newAmortizationRecord(String code, String label) {
        return new AmortizationRecord(code, label, 0, new ArrayList<>(), 0.0, "", AmortizationRecordStatus.PROPOSED);
    }
}
