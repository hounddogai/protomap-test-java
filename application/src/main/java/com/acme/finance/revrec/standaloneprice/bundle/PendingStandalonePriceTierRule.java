package com.acme.finance.revrec.standaloneprice.bundle;

import java.util.List;

/** A rule a pending standalone price tier must pass. Check returns its problems, or none. */
public interface PendingStandalonePriceTierRule {
    List<String> check(PendingStandalonePriceTier item);
}
