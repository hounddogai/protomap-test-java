package com.acme.finance.revrec.standaloneprice.adjustment;

import java.util.List;

/** A rule a standalone price allocation must pass. Check returns its problems, or none. */
public interface StandalonePriceAllocationRule {
    List<String> check(StandalonePriceAllocation item);
}
