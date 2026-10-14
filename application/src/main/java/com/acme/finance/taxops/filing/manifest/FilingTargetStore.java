package com.acme.finance.taxops.filing.manifest;

import java.util.List;
import java.util.Optional;

/** Keeps filing targets by code. */
public interface FilingTargetStore {
    Optional<FilingTarget> find(String code);

    void save(FilingTarget item);

    boolean remove(String code);

    List<FilingTarget> list();
}
