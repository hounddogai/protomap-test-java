package com.acme.finance.leasing.rightofuse.exception;

import java.util.List;
import java.util.Optional;

/** Keeps right of use exceptions by code. */
public interface RightOfUseExceptionStore {
    Optional<RightOfUseException> find(String code);

    void save(RightOfUseException item);

    boolean remove(String code);

    List<RightOfUseException> list();
}
