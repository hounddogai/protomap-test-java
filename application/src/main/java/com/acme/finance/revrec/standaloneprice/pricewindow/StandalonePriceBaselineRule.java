package com.acme.finance.revrec.standaloneprice.pricewindow;

import java.util.List;

/** A rule a standalone price baseline must pass. Check returns its problems, or none. */
public interface StandalonePriceBaselineRule {
    List<String> check(StandalonePriceBaseline item);
}
