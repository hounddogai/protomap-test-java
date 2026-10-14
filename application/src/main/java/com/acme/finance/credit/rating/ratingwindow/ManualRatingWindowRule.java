package com.acme.finance.credit.rating.ratingwindow;

import java.util.List;

/** A rule a manual rating window must pass. Check returns its problems, or none. */
public interface ManualRatingWindowRule {
    List<String> check(ManualRatingWindow item);
}
