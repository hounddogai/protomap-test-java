package com.acme.finance.revrec.contract.agreement;

import java.util.List;

/** A rule a contract agreement must pass. Check returns its problems, or none. */
public interface ContractAgreementRule {
    List<String> check(ContractAgreement item);
}
