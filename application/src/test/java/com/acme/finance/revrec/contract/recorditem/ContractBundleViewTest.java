package com.acme.finance.revrec.contract.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ContractBundleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ContractBundle item = ContractBundles.newContractBundle("code-470", "name-627");
        ContractBundleView view = ContractBundleViews.toContractBundleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ContractBundleViews.toContractBundleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
