package com.acme.finance.investor.nav.template;

import java.util.List;
import java.util.Optional;

/** Keeps nav exceptions by code. */
public interface NavExceptionStore {
    Optional<NavException> find(String code);

    void save(NavException item);

    boolean remove(String code);

    List<NavException> list();
}
