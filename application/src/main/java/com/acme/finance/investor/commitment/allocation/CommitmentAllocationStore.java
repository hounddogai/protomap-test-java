package com.acme.finance.investor.commitment.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps commitment allocations by code. */
public interface CommitmentAllocationStore {
    Optional<CommitmentAllocation> find(String code);

    void save(CommitmentAllocation item);

    boolean remove(String code);

    List<CommitmentAllocation> list();
}
