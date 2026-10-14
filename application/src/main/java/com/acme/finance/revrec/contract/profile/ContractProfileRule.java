package com.acme.finance.revrec.contract.profile;

import java.util.List;

/** A rule a contract profile must pass. Check returns its problems, or none. */
public interface ContractProfileRule {
    List<String> check(ContractProfile item);
}
