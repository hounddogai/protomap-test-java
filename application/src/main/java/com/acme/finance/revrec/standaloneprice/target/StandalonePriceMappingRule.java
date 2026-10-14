package com.acme.finance.revrec.standaloneprice.target;

import java.util.List;

/** A rule a standalone price mapping must pass. Check returns its problems, or none. */
public interface StandalonePriceMappingRule {
    List<String> check(StandalonePriceMapping item);
}
