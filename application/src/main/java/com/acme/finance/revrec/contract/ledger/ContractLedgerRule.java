package com.acme.finance.revrec.contract.ledger;

import java.util.List;

/** A rule a contract ledger must pass. Check returns its problems, or none. */
public interface ContractLedgerRule {
    List<String> check(ContractLedger item);
}
