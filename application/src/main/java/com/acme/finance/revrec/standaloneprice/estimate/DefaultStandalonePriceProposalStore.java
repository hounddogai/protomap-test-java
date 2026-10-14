package com.acme.finance.revrec.standaloneprice.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps default standalone price proposals by code. */
public interface DefaultStandalonePriceProposalStore {
    Optional<DefaultStandalonePriceProposal> find(String code);

    void save(DefaultStandalonePriceProposal item);

    boolean remove(String code);

    List<DefaultStandalonePriceProposal> list();
}
