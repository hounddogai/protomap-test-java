package com.acme.finance.credit.rating.target;

import java.util.HashMap;

public final class RatingDrafts {
    private RatingDrafts() {}

    /** Starts a rating draft in status planned. */
    public static RatingDraft newRatingDraft(String code, String label) {
        return new RatingDraft(code, label, 0, new HashMap<>(), "", 0, RatingDraftStatus.PLANNED);
    }
}
