package com.acme.finance.leasing.amortization.amortizationdraft;

import java.util.List;
import java.util.Optional;

/** Keeps manual amortization digests by code. */
public interface ManualAmortizationDigestStore {
    Optional<ManualAmortizationDigest> find(String code);

    void save(ManualAmortizationDigest item);

    boolean remove(String code);

    List<ManualAmortizationDigest> list();
}
