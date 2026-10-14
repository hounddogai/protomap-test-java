package com.acme.finance.revrec.contract.contractagreement;

import java.util.List;

/** A rule a contract preference must pass. Check returns its problems, or none. */
public interface ContractPreferenceRule {
    List<String> check(ContractPreference item);
}
