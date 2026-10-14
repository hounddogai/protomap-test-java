package com.acme.finance.closeops.journal.journalpolicy;

import java.util.List;
import java.util.Optional;

/** Keeps journal manifests by code. */
public interface JournalManifestStore {
    Optional<JournalManifest> find(String code);

    void save(JournalManifest item);

    boolean remove(String code);

    List<JournalManifest> list();
}
