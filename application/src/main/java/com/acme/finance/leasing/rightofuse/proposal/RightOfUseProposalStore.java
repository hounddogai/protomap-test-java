package com.acme.finance.leasing.rightofuse.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps right of use proposals by code. */
public interface RightOfUseProposalStore {
    Optional<RightOfUseProposal> find(String code);

    void save(RightOfUseProposal item);

    boolean remove(String code);

    List<RightOfUseProposal> list();
}
