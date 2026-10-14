package com.acme.finance.taxops.filing.request;

import java.util.List;
import java.util.Optional;

/** Keeps filing requests by code. */
public interface FilingRequestStore {
    Optional<FilingRequest> find(String code);

    void save(FilingRequest item);

    boolean remove(String code);

    List<FilingRequest> list();
}
