package com.acme.finance.regreport.filing.checkpoint;

import java.util.List;
import java.util.Optional;

/** Keeps filing proposals by code. */
public interface FilingProposalStore {
    Optional<FilingProposal> find(String code);

    void save(FilingProposal item);

    boolean remove(String code);

    List<FilingProposal> list();
}
