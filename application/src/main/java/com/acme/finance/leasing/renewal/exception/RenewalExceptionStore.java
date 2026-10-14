package com.acme.finance.leasing.renewal.exception;

import java.util.List;
import java.util.Optional;

/** Keeps renewal exceptions by code. */
public interface RenewalExceptionStore {
    Optional<RenewalException> find(String code);

    void save(RenewalException item);

    boolean remove(String code);

    List<RenewalException> list();
}
