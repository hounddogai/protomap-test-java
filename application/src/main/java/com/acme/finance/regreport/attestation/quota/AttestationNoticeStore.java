package com.acme.finance.regreport.attestation.quota;

import java.util.List;
import java.util.Optional;

/** Keeps attestation notices by code. */
public interface AttestationNoticeStore {
    Optional<AttestationNotice> find(String code);

    void save(AttestationNotice item);

    boolean remove(String code);

    List<AttestationNotice> list();
}
