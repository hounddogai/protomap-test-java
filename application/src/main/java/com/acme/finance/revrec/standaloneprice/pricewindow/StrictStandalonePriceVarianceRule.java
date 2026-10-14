package com.acme.finance.revrec.standaloneprice.pricewindow;

import java.util.List;

/** A rule a strict standalone price variance must pass. Check returns its problems, or none. */
public interface StrictStandalonePriceVarianceRule {
    List<String> check(StrictStandalonePriceVariance item);
}
