package com.acme.finance.revrec.contract.allocation;

import java.util.List;

/** A rule a manual contract allocation must pass. Check returns its problems, or none. */
public interface ManualContractAllocationRule {
    List<String> check(ManualContractAllocation item);
}
