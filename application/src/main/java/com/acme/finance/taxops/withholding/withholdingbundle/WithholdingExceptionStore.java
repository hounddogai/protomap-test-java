package com.acme.finance.taxops.withholding.withholdingbundle;

import java.util.List;
import java.util.Optional;

/** Keeps withholding exceptions by code. */
public interface WithholdingExceptionStore {
    Optional<WithholdingException> find(String code);

    void save(WithholdingException item);

    boolean remove(String code);

    List<WithholdingException> list();
}
