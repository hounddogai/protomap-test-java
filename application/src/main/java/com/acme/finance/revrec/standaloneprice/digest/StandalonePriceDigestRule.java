package com.acme.finance.revrec.standaloneprice.digest;

import java.util.List;

/** A rule a standalone price digest must pass. Check returns its problems, or none. */
public interface StandalonePriceDigestRule {
    List<String> check(StandalonePriceDigest item);
}
