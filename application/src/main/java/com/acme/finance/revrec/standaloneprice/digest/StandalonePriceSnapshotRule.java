package com.acme.finance.revrec.standaloneprice.digest;

import java.util.List;

/** A rule a standalone price snapshot must pass. Check returns its problems, or none. */
public interface StandalonePriceSnapshotRule {
    List<String> check(StandalonePriceSnapshot item);
}
