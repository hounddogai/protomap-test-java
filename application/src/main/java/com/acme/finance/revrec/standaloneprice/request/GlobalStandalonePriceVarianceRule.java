package com.acme.finance.revrec.standaloneprice.request;

import java.util.List;

/** A rule a global standalone price variance must pass. Check returns its problems, or none. */
public interface GlobalStandalonePriceVarianceRule {
    List<String> check(GlobalStandalonePriceVariance item);
}
