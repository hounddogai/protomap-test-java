package com.acme.finance.regreport.attestation.attestationclaim;

import java.util.List;
import java.util.Optional;

/** Keeps regional attestation notices by code. */
public interface RegionalAttestationNoticeStore {
    Optional<RegionalAttestationNotice> find(String code);

    void save(RegionalAttestationNotice item);

    boolean remove(String code);

    List<RegionalAttestationNotice> list();
}
