package com.acme.finance.revrec.contract.baseline;

import java.util.List;

/** A rule a primary contract cycle must pass. Check returns its problems, or none. */
public interface PrimaryContractCycleRule {
    List<String> check(PrimaryContractCycle item);
}
