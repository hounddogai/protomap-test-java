package com.acme.finance.regreport.attestation.quota;

import java.util.List;
import java.util.Optional;

/** Keeps capped attestation notices by code. */
public interface CappedAttestationNoticeStore {
    Optional<CappedAttestationNotice> find(String code);

    void save(CappedAttestationNotice item);

    boolean remove(String code);

    List<CappedAttestationNotice> list();
}
