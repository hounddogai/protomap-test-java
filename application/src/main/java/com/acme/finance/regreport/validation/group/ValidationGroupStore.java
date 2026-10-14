package com.acme.finance.regreport.validation.group;

import java.util.List;
import java.util.Optional;

/** Keeps validation groups by code. */
public interface ValidationGroupStore {
    Optional<ValidationGroup> find(String code);

    void save(ValidationGroup item);

    boolean remove(String code);

    List<ValidationGroup> list();
}
