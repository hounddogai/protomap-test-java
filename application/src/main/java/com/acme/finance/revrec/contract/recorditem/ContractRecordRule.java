package com.acme.finance.revrec.contract.recorditem;

import java.util.List;

/** A rule a contract record must pass. Check returns its problems, or none. */
public interface ContractRecordRule {
    List<String> check(ContractRecord item);
}
