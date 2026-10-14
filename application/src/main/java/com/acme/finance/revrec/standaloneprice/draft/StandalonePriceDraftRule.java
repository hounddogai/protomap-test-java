package com.acme.finance.revrec.standaloneprice.draft;

import java.util.List;

/** A rule a standalone price draft must pass. Check returns its problems, or none. */
public interface StandalonePriceDraftRule {
    List<String> check(StandalonePriceDraft item);
}
