package com.acme.finance.revrec.standaloneprice.metric;

import java.util.List;

/** A rule a standalone price metric must pass. Check returns its problems, or none. */
public interface StandalonePriceMetricRule {
    List<String> check(StandalonePriceMetric item);
}
