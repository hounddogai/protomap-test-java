package com.acme.finance.regreport.filing.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps primary filing exceptions by code. */
public interface PrimaryFilingExceptionStore {
    Optional<PrimaryFilingException> find(String code);

    void save(PrimaryFilingException item);

    boolean remove(String code);

    List<PrimaryFilingException> list();
}
