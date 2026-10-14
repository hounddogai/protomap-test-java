package com.acme.finance.revrec.standaloneprice.pricemanifest;

import java.util.List;
import java.util.Optional;

/** Keeps lenient standalone price manifests by code. */
public interface LenientStandalonePriceManifestStore {
    Optional<LenientStandalonePriceManifest> find(String code);

    void save(LenientStandalonePriceManifest item);

    boolean remove(String code);

    List<LenientStandalonePriceManifest> list();
}
