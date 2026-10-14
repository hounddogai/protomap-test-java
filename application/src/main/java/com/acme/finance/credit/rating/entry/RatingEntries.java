package com.acme.finance.credit.rating.entry;

import java.util.HashMap;

public final class RatingEntries {
    private RatingEntries() {}

    /** Starts a rating entry in status requested. */
    public static RatingEntry newRatingEntry(String code, String title) {
        return new RatingEntry(code, title, 0.0, 0.0, new HashMap<>(), 0, 0.0, RatingEntryStatus.REQUESTED);
    }
}
