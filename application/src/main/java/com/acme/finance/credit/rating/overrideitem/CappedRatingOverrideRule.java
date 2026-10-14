package com.acme.finance.credit.rating.overrideitem;

import java.util.List;

/** A rule a capped rating override must pass. Check returns its problems, or none. */
public interface CappedRatingOverrideRule {
    List<String> check(CappedRatingOverride item);
}
