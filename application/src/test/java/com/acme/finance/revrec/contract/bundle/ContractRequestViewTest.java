package com.acme.finance.revrec.contract.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ContractRequestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ContractRequest item = ContractRequests.newContractRequest("code-579", "label-730");
        ContractRequestView view = ContractRequestViews.toContractRequestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ContractRequestViews.toContractRequestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
