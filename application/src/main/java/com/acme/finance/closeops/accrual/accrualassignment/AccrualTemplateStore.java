package com.acme.finance.closeops.accrual.accrualassignment;

import java.util.List;
import java.util.Optional;

/** Keeps accrual templates by code. */
public interface AccrualTemplateStore {
    Optional<AccrualTemplate> find(String code);

    void save(AccrualTemplate item);

    boolean remove(String code);

    List<AccrualTemplate> list();
}
