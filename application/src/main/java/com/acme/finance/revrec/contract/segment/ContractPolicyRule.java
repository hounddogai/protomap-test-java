package com.acme.finance.revrec.contract.segment;

import java.util.List;

/** A rule a contract policy must pass. Check returns its problems, or none. */
public interface ContractPolicyRule {
    List<String> check(ContractPolicy item);
}
