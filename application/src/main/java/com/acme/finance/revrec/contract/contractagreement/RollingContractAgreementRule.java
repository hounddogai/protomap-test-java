package com.acme.finance.revrec.contract.contractagreement;

import java.util.List;

/** A rule a rolling contract agreement must pass. Check returns its problems, or none. */
public interface RollingContractAgreementRule {
    List<String> check(RollingContractAgreement item);
}
