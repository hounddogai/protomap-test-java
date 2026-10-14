package com.acme.finance.regreport.template.notice;

import java.util.List;
import java.util.Optional;

/** Keeps template snapshots by code. */
public interface TemplateSnapshotStore {
    Optional<TemplateSnapshot> find(String code);

    void save(TemplateSnapshot item);

    boolean remove(String code);

    List<TemplateSnapshot> list();
}
