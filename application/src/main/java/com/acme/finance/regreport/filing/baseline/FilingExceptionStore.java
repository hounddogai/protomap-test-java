package com.acme.finance.regreport.filing.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps filing exceptions by code. */
public interface FilingExceptionStore {
    Optional<FilingException> find(String code);

    void save(FilingException item);

    boolean remove(String code);

    List<FilingException> list();
}
