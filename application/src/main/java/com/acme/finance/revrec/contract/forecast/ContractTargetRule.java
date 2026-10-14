package com.acme.finance.revrec.contract.forecast;

import java.util.List;

/** A rule a contract target must pass. Check returns its problems, or none. */
public interface ContractTargetRule {
    List<String> check(ContractTarget item);
}
