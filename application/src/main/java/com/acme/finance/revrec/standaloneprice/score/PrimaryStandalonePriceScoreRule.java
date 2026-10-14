package com.acme.finance.revrec.standaloneprice.score;

import java.util.List;

/** A rule a primary standalone price score must pass. Check returns its problems, or none. */
public interface PrimaryStandalonePriceScoreRule {
    List<String> check(PrimaryStandalonePriceScore item);
}
