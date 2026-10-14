package com.acme.finance.revrec.contract.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ContractWindowViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ContractWindow item = ContractWindows.newContractWindow("code-294", "label-501");
        ContractWindowView view = ContractWindowViews.toContractWindowView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ContractWindowViews.toContractWindowViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
