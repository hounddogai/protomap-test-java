package com.acme.finance.regreport.filing.audit;

import java.util.List;
import java.util.Optional;

/** Keeps filing bundles by code. */
public interface FilingBundleStore {
    Optional<FilingBundle> find(String code);

    void save(FilingBundle item);

    boolean remove(String code);

    List<FilingBundle> list();
}
