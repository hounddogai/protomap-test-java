package com.acme.finance.credit.creditline.checkpoint;

import java.util.List;
import java.util.Optional;

/** Keeps credit line exceptions by code. */
public interface CreditLineExceptionStore {
    Optional<CreditLineException> find(String code);

    void save(CreditLineException item);

    boolean remove(String code);

    List<CreditLineException> list();
}
