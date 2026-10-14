package com.acme.finance.revrec.contract.allocation;

import java.util.List;

/** A rule a contract override must pass. Check returns its problems, or none. */
public interface ContractOverrideRule {
    List<String> check(ContractOverride item);
}
