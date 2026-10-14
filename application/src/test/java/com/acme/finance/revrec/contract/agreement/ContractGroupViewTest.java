package com.acme.finance.revrec.contract.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ContractGroupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ContractGroup item = ContractGroups.newContractGroup("code-903", "label-599");
        ContractGroupView view = ContractGroupViews.toContractGroupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ContractGroupViews.toContractGroupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
