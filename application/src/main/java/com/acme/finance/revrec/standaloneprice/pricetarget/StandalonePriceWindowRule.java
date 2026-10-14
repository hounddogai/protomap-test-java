package com.acme.finance.revrec.standaloneprice.pricetarget;

import java.util.List;

/** A rule a standalone price window must pass. Check returns its problems, or none. */
public interface StandalonePriceWindowRule {
    List<String> check(StandalonePriceWindow item);
}
