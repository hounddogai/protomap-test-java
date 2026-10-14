package com.acme.finance.revrec.contract.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ContractProfileViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ContractProfile item = ContractProfiles.newContractProfile("code-371", "title-735");
        ContractProfileView view = ContractProfileViews.toContractProfileView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ContractProfileViews.toContractProfileViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
