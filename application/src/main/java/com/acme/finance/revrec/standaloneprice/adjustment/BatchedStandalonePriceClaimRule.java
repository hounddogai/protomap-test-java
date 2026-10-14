package com.acme.finance.revrec.standaloneprice.adjustment;

import java.util.List;

/** A rule a batched standalone price claim must pass. Check returns its problems, or none. */
public interface BatchedStandalonePriceClaimRule {
    List<String> check(BatchedStandalonePriceClaim item);
}
