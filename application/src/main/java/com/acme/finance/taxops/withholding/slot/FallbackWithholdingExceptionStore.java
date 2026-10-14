package com.acme.finance.taxops.withholding.slot;

import java.util.List;
import java.util.Optional;

/** Keeps fallback withholding exceptions by code. */
public interface FallbackWithholdingExceptionStore {
    Optional<FallbackWithholdingException> find(String code);

    void save(FallbackWithholdingException item);

    boolean remove(String code);

    List<FallbackWithholdingException> list();
}
