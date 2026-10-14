package com.acme.finance.revrec.billing.checkpoint;

import java.util.List;
import java.util.Optional;

/** Keeps billing tiers by code. */
public interface BillingTierStore {
    Optional<BillingTier> find(String code);

    void save(BillingTier item);

    boolean remove(String code);

    List<BillingTier> list();
}
