package com.acme.finance.revrec.contract.agreement;

import java.util.List;

/** A rule a contract exception must pass. Check returns its problems, or none. */
public interface ContractExceptionRule {
    List<String> check(ContractException item);
}
