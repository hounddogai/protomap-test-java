package com.acme.finance.credit.rating.adjustment;

public final class RatingSlots {
    private RatingSlots() {}

    /** Starts a rating slot in status idle. */
    public static RatingSlot newRatingSlot(String code, String name) {
        return new RatingSlot(code, name, 0.0, 0, 0.0, 0.0, 0.0, 0.0, 0, 0, RatingSlotStatus.IDLE);
    }
}
