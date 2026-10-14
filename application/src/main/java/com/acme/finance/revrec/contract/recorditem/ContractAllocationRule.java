package com.acme.finance.revrec.contract.recorditem;

import java.util.List;

/** A rule a contract allocation must pass. Check returns its problems, or none. */
public interface ContractAllocationRule {
    List<String> check(ContractAllocation item);
}
