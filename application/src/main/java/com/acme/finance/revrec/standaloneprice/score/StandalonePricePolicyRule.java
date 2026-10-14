package com.acme.finance.revrec.standaloneprice.score;

import java.util.List;

/** A rule a standalone price policy must pass. Check returns its problems, or none. */
public interface StandalonePricePolicyRule {
    List<String> check(StandalonePricePolicy item);
}
