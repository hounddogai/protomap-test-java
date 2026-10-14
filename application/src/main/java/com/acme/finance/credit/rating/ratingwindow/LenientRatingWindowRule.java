package com.acme.finance.credit.rating.ratingwindow;

import java.util.List;

/** A rule a lenient rating window must pass. Check returns its problems, or none. */
public interface LenientRatingWindowRule {
    List<String> check(LenientRatingWindow item);
}
