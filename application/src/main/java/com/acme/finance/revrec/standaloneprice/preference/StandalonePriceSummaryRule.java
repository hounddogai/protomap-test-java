package com.acme.finance.revrec.standaloneprice.preference;

import java.util.List;

/** A rule a standalone price summary must pass. Check returns its problems, or none. */
public interface StandalonePriceSummaryRule {
    List<String> check(StandalonePriceSummary item);
}
