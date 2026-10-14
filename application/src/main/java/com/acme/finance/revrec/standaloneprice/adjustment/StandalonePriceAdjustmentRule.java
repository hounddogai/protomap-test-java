package com.acme.finance.revrec.standaloneprice.adjustment;

import java.util.List;

/** A rule a standalone price adjustment must pass. Check returns its problems, or none. */
public interface StandalonePriceAdjustmentRule {
    List<String> check(StandalonePriceAdjustment item);
}
