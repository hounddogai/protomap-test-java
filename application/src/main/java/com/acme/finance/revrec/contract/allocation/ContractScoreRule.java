package com.acme.finance.revrec.contract.allocation;

import java.util.List;

/** A rule a contract score must pass. Check returns its problems, or none. */
public interface ContractScoreRule {
    List<String> check(ContractScore item);
}
