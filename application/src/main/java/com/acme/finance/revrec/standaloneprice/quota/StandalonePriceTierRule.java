package com.acme.finance.revrec.standaloneprice.quota;

import java.util.List;

/** A rule a standalone price tier must pass. Check returns its problems, or none. */
public interface StandalonePriceTierRule {
    List<String> check(StandalonePriceTier item);
}
