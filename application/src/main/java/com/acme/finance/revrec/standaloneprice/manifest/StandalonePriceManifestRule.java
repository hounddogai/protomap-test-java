package com.acme.finance.revrec.standaloneprice.manifest;

import java.util.List;

/** A rule a standalone price manifest must pass. Check returns its problems, or none. */
public interface StandalonePriceManifestRule {
    List<String> check(StandalonePriceManifest item);
}
