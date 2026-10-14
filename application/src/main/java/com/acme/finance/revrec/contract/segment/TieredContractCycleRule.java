package com.acme.finance.revrec.contract.segment;

import java.util.List;

/** A rule a tiered contract cycle must pass. Check returns its problems, or none. */
public interface TieredContractCycleRule {
    List<String> check(TieredContractCycle item);
}
