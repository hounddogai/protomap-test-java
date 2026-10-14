package com.acme.finance.cashmgmt.bankstatement.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps capped bank statement digests by code. */
public interface CappedBankStatementDigestStore {
    Optional<CappedBankStatementDigest> find(String code);

    void save(CappedBankStatementDigest item);

    boolean remove(String code);

    List<CappedBankStatementDigest> list();
}
