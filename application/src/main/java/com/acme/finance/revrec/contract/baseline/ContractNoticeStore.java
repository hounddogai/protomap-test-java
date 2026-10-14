package com.acme.finance.revrec.contract.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps contract notices by code. */
public interface ContractNoticeStore {
    Optional<ContractNotice> find(String code);

    void save(ContractNotice item);

    boolean remove(String code);

    List<ContractNotice> list();
}
