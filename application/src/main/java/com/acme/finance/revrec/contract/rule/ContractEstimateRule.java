package com.acme.finance.revrec.contract.rule;

import java.util.List;

/** A rule a contract estimate must pass. Check returns its problems, or none. */
public interface ContractEstimateRule {
    List<String> check(ContractEstimate item);
}
