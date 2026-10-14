package com.acme.finance.revrec.standaloneprice.pricetarget;

import java.util.List;

/** A rule a pending standalone price metric must pass. Check returns its problems, or none. */
public interface PendingStandalonePriceMetricRule {
    List<String> check(PendingStandalonePriceMetric item);
}
