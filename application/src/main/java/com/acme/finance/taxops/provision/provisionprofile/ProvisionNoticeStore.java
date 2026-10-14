package com.acme.finance.taxops.provision.provisionprofile;

import java.util.List;
import java.util.Optional;

/** Keeps provision notices by code. */
public interface ProvisionNoticeStore {
    Optional<ProvisionNotice> find(String code);

    void save(ProvisionNotice item);

    boolean remove(String code);

    List<ProvisionNotice> list();
}
