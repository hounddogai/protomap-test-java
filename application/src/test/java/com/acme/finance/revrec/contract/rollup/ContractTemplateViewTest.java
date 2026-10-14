package com.acme.finance.revrec.contract.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ContractTemplateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ContractTemplate item = ContractTemplates.newContractTemplate("code-71", "label-10");
        ContractTemplateView view = ContractTemplateViews.toContractTemplateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ContractTemplateViews.toContractTemplateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
