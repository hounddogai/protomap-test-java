package com.acme.finance.spendctl.approvalchain.overrideitem;

import java.util.List;
import java.util.Optional;

/** Keeps approval chain preferences by code. */
public interface ApprovalChainPreferenceStore {
    Optional<ApprovalChainPreference> find(String code);

    void save(ApprovalChainPreference item);

    boolean remove(String code);

    List<ApprovalChainPreference> list();
}
