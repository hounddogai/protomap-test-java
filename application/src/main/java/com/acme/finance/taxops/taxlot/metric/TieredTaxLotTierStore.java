package com.acme.finance.taxops.taxlot.metric;

import java.util.List;
import java.util.Optional;

/** Keeps tiered tax lot tiers by code. */
public interface TieredTaxLotTierStore {
    Optional<TieredTaxLotTier> find(String code);

    void save(TieredTaxLotTier item);

    boolean remove(String code);

    List<TieredTaxLotTier> list();
}
