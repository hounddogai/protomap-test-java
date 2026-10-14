package com.acme.finance.revrec.contract.rule;

import java.util.List;

/** A rule a contract rule must pass. Check returns its problems, or none. */
public interface ContractRuleRule {
    List<String> check(ContractRule item);
}
