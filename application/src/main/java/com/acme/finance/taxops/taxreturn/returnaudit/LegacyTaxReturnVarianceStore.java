package com.acme.finance.taxops.taxreturn.returnaudit;

import java.util.List;
import java.util.Optional;

/** Keeps legacy tax return variances by code. */
public interface LegacyTaxReturnVarianceStore {
    Optional<LegacyTaxReturnVariance> find(String code);

    void save(LegacyTaxReturnVariance item);

    boolean remove(String code);

    List<LegacyTaxReturnVariance> list();
}
