package com.acme.finance.credit.rating.cycle;

public final class ManualRatingEntries {
    private ManualRatingEntries() {}

    /** Starts a manual rating entry in status planned. */
    public static ManualRatingEntry newManualRatingEntry(String code, String name) {
        return new ManualRatingEntry(code, name, "", 0.0, 0, "", 0.0, 0.0, "", 0.0, ManualRatingEntryStatus.PLANNED);
    }
}
