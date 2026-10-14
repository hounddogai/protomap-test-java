package com.acme.finance.revrec.standaloneprice.bundle;

import java.util.List;

/** A rule a rolling standalone price score must pass. Check returns its problems, or none. */
public interface RollingStandalonePriceScoreRule {
    List<String> check(RollingStandalonePriceScore item);
}
