package com.acme.finance.credit.rating.adjustment;

import java.util.List;

/** A rule a rating slot must pass. Check returns its problems, or none. */
public interface RatingSlotRule {
    List<String> check(RatingSlot item);
}
