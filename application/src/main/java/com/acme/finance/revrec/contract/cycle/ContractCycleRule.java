package com.acme.finance.revrec.contract.cycle;

import java.util.List;

/** A rule a contract cycle must pass. Check returns its problems, or none. */
public interface ContractCycleRule {
    List<String> check(ContractCycle item);
}
