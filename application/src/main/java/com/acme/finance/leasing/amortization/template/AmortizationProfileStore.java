package com.acme.finance.leasing.amortization.template;

import java.util.List;
import java.util.Optional;

/** Keeps amortization profiles by code. */
public interface AmortizationProfileStore {
    Optional<AmortizationProfile> find(String code);

    void save(AmortizationProfile item);

    boolean remove(String code);

    List<AmortizationProfile> list();
}
