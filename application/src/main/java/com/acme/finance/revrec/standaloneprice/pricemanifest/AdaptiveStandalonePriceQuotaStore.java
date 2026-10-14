package com.acme.finance.revrec.standaloneprice.pricemanifest;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive standalone price quotas by code. */
public interface AdaptiveStandalonePriceQuotaStore {
    Optional<AdaptiveStandalonePriceQuota> find(String code);

    void save(AdaptiveStandalonePriceQuota item);

    boolean remove(String code);

    List<AdaptiveStandalonePriceQuota> list();
}
