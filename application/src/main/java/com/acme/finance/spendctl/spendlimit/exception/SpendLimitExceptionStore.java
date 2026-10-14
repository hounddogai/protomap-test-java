package com.acme.finance.spendctl.spendlimit.exception;

import java.util.List;
import java.util.Optional;

/** Keeps spend limit exceptions by code. */
public interface SpendLimitExceptionStore {
    Optional<SpendLimitException> find(String code);

    void save(SpendLimitException item);

    boolean remove(String code);

    List<SpendLimitException> list();
}
