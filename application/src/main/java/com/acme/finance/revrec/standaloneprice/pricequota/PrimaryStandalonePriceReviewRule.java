package com.acme.finance.revrec.standaloneprice.pricequota;

import java.util.List;

/** A rule a primary standalone price review must pass. Check returns its problems, or none. */
public interface PrimaryStandalonePriceReviewRule {
    List<String> check(PrimaryStandalonePriceReview item);
}
