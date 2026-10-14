package com.acme.finance.cashmgmt.bankstatement.snapshot;

import java.util.List;
import java.util.Optional;

/** Keeps bank statement allocations by code. */
public interface BankStatementAllocationStore {
    Optional<BankStatementAllocation> find(String code);

    void save(BankStatementAllocation item);

    boolean remove(String code);

    List<BankStatementAllocation> list();
}
