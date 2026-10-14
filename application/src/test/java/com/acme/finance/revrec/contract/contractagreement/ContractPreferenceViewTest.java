package com.acme.finance.revrec.contract.contractagreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ContractPreferenceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ContractPreference item = ContractPreferences.newContractPreference("code-916", "title-780");
        ContractPreferenceView view = ContractPreferenceViews.toContractPreferenceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ContractPreferenceViews.toContractPreferenceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
