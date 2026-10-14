package com.acme.finance.revrec.standaloneprice.pricetarget;

import java.util.List;

/** A rule a primary standalone price target must pass. Check returns its problems, or none. */
public interface PrimaryStandalonePriceTargetRule {
    List<String> check(PrimaryStandalonePriceTarget item);
}
