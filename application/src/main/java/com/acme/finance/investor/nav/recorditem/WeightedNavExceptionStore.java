package com.acme.finance.investor.nav.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps weighted nav exceptions by code. */
public interface WeightedNavExceptionStore {
    Optional<WeightedNavException> find(String code);

    void save(WeightedNavException item);

    boolean remove(String code);

    List<WeightedNavException> list();
}
