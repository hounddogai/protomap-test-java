package com.acme.finance.revrec.contract.rollup;

import java.util.List;

/** A rule a contract template must pass. Check returns its problems, or none. */
public interface ContractTemplateRule {
    List<String> check(ContractTemplate item);
}
