package com.acme.finance.credit.rating.seasonalratingwindow;

import java.util.List;

/** A rule a primary rating override must pass. Check returns its problems, or none. */
public interface PrimaryRatingOverrideRule {
    List<String> check(PrimaryRatingOverride item);
}
