package com.acme.finance.revrec.standaloneprice.adjustment;

import java.util.List;

/** A rule a rolling standalone price review must pass. Check returns its problems, or none. */
public interface RollingStandalonePriceReviewRule {
    List<String> check(RollingStandalonePriceReview item);
}
