package com.acme.finance.revrec.standaloneprice.checkpoint;

import java.util.List;

/** A rule a standalone price claim must pass. Check returns its problems, or none. */
public interface StandalonePriceClaimRule {
    List<String> check(StandalonePriceClaim item);
}
