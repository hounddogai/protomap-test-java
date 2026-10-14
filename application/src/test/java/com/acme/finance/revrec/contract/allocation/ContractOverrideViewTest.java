package com.acme.finance.revrec.contract.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ContractOverrideViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ContractOverride item = ContractOverrides.newContractOverride("code-88", "name-976");
        ContractOverrideView view = ContractOverrideViews.toContractOverrideView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ContractOverrideViews.toContractOverrideViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
