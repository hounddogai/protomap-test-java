package com.acme.finance.revrec.standaloneprice.target;

import java.util.List;

/** A rule a standalone price target must pass. Check returns its problems, or none. */
public interface StandalonePriceTargetRule {
    List<String> check(StandalonePriceTarget item);
}
