package com.acme.finance.regreport.validation.claim;

import java.util.List;
import java.util.Optional;

/** Keeps validation notices by code. */
public interface ValidationNoticeStore {
    Optional<ValidationNotice> find(String code);

    void save(ValidationNotice item);

    boolean remove(String code);

    List<ValidationNotice> list();
}
