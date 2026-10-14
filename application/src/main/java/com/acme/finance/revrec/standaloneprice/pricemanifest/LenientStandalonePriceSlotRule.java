package com.acme.finance.revrec.standaloneprice.pricemanifest;

import java.util.List;

/** A rule a lenient standalone price slot must pass. Check returns its problems, or none. */
public interface LenientStandalonePriceSlotRule {
    List<String> check(LenientStandalonePriceSlot item);
}
