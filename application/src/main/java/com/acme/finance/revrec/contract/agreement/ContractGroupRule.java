package com.acme.finance.revrec.contract.agreement;

import java.util.List;

/** A rule a contract group must pass. Check returns its problems, or none. */
public interface ContractGroupRule {
    List<String> check(ContractGroup item);
}
