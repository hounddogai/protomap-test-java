package com.acme.finance.revrec.standaloneprice.draft;

public final class StandalonePriceDrafts {
    private StandalonePriceDrafts() {}

    /** Starts a standalone price draft in status requested. */
    public static StandalonePriceDraft newStandalonePriceDraft(String code, String title) {
        return new StandalonePriceDraft(code, title, "", 0, "", StandalonePriceDraftStatus.REQUESTED);
    }
}
