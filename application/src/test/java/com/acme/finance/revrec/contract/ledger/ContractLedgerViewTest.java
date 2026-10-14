package com.acme.finance.revrec.contract.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ContractLedgerViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ContractLedger item = ContractLedgers.newContractLedger("code-148", "title-323");
        ContractLedgerView view = ContractLedgerViews.toContractLedgerView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ContractLedgerViews.toContractLedgerViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
