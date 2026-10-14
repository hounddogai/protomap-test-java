package com.acme.finance.taxops.provision.provisionthreshold;

import java.util.ArrayList;
import java.util.List;

public record ProvisionRuleLedgerCodeLengthRule(int maxLength) implements ProvisionRuleRule {
    @Override
    public List<String> check(ProvisionRule item) {
        int size = item.getLedgerCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("ledger code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
