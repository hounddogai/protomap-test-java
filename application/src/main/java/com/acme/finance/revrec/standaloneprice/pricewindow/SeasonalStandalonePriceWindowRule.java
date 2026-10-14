package com.acme.finance.revrec.standaloneprice.pricewindow;

import java.util.List;

/** A rule a seasonal standalone price window must pass. Check returns its problems, or none. */
public interface SeasonalStandalonePriceWindowRule {
    List<String> check(SeasonalStandalonePriceWindow item);
}
