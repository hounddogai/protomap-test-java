package com.acme.finance.cashmgmt.cashposition.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CashPositionTemplateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CashPositionTemplate item = CashPositionTemplates.newCashPositionTemplate("code-138", "title-330");
        CashPositionTemplateView view = CashPositionTemplateViews.toCashPositionTemplateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CashPositionTemplateViews.toCashPositionTemplateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
