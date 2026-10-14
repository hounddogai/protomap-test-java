package com.acme.finance.regreport.filing.summary;

public final class FilingRollups {
    private FilingRollups() {}

    /** Starts a filing rollup in status open. */
    public static FilingRollup newFilingRollup(String code, String label) {
        return new FilingRollup(code, label, "", false, 0, FilingRollupStatus.OPEN);
    }
}
