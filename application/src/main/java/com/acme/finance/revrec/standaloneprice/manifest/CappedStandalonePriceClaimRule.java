package com.acme.finance.revrec.standaloneprice.manifest;

import java.util.List;

/** A rule a capped standalone price claim must pass. Check returns its problems, or none. */
public interface CappedStandalonePriceClaimRule {
    List<String> check(CappedStandalonePriceClaim item);
}
