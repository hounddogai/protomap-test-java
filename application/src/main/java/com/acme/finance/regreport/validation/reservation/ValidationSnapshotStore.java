package com.acme.finance.regreport.validation.reservation;

import java.util.List;
import java.util.Optional;

/** Keeps validation snapshots by code. */
public interface ValidationSnapshotStore {
    Optional<ValidationSnapshot> find(String code);

    void save(ValidationSnapshot item);

    boolean remove(String code);

    List<ValidationSnapshot> list();
}
