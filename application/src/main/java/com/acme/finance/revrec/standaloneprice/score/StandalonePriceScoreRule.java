package com.acme.finance.revrec.standaloneprice.score;

import java.util.List;

/** A rule a standalone price score must pass. Check returns its problems, or none. */
public interface StandalonePriceScoreRule {
    List<String> check(StandalonePriceScore item);
}
