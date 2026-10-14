package com.acme.finance.taxops.taxreturn.profile;

import java.util.List;
import java.util.Optional;

/** Keeps primary tax return profiles by code. */
public interface PrimaryTaxReturnProfileStore {
    Optional<PrimaryTaxReturnProfile> find(String code);

    void save(PrimaryTaxReturnProfile item);

    boolean remove(String code);

    List<PrimaryTaxReturnProfile> list();
}
