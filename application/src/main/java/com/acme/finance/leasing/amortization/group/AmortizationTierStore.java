package com.acme.finance.leasing.amortization.group;

import java.util.List;
import java.util.Optional;

/** Keeps amortization tiers by code. */
public interface AmortizationTierStore {
    Optional<AmortizationTier> find(String code);

    void save(AmortizationTier item);

    boolean remove(String code);

    List<AmortizationTier> list();
}
