package com.acme.finance.taxops.filing.cycle;

public final class FilingCycles {
    private FilingCycles() {}

    /** Starts a filing cycle in status draft. */
    public static FilingCycle newFilingCycle(String code, String label) {
        return new FilingCycle(code, label, "", 0, 0.0, FilingCycleStatus.DRAFT);
    }
}
