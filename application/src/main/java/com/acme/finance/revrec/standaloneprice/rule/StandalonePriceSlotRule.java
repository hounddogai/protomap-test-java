package com.acme.finance.revrec.standaloneprice.rule;

import java.util.List;

/** A rule a standalone price slot must pass. Check returns its problems, or none. */
public interface StandalonePriceSlotRule {
    List<String> check(StandalonePriceSlot item);
}
