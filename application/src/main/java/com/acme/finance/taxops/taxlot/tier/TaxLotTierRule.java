package com.acme.finance.taxops.taxlot.tier;

import java.util.List;

/** A rule a tax lot tier must pass. Check returns its problems, or none. */
public interface TaxLotTierRule {
    List<String> check(TaxLotTier item);
}
