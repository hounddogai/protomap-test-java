package com.acme.finance.regreport.filing.quota;

import java.util.List;
import java.util.Optional;

/** Keeps filing groups by code. */
public interface FilingGroupStore {
    Optional<FilingGroup> find(String code);

    void save(FilingGroup item);

    boolean remove(String code);

    List<FilingGroup> list();
}
