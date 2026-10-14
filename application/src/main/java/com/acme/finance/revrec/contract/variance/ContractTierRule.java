package com.acme.finance.revrec.contract.variance;

import java.util.List;

/** A rule a contract tier must pass. Check returns its problems, or none. */
public interface ContractTierRule {
    List<String> check(ContractTier item);
}
