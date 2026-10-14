package com.acme.finance.revrec.contract.rollup;

import java.util.List;

/** A rule a contract claim must pass. Check returns its problems, or none. */
public interface ContractClaimRule {
    List<String> check(ContractClaim item);
}
