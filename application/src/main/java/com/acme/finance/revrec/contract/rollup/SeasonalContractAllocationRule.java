package com.acme.finance.revrec.contract.rollup;

import java.util.List;

/** A rule a seasonal contract allocation must pass. Check returns its problems, or none. */
public interface SeasonalContractAllocationRule {
    List<String> check(SeasonalContractAllocation item);
}
