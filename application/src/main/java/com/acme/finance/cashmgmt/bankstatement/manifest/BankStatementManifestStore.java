package com.acme.finance.cashmgmt.bankstatement.manifest;

import java.util.List;
import java.util.Optional;

/** Keeps bank statement manifests by code. */
public interface BankStatementManifestStore {
    Optional<BankStatementManifest> find(String code);

    void save(BankStatementManifest item);

    boolean remove(String code);

    List<BankStatementManifest> list();
}
