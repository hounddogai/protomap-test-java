package com.acme.finance.revrec.standaloneprice.window;

import java.util.List;

/** A rule a global standalone price slot must pass. Check returns its problems, or none. */
public interface GlobalStandalonePriceSlotRule {
    List<String> check(GlobalStandalonePriceSlot item);
}
