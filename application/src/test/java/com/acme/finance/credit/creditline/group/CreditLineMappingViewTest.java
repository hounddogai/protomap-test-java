package com.acme.finance.credit.creditline.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CreditLineMappingViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CreditLineMapping item = CreditLineMappings.newCreditLineMapping("code-529", "title-11");
        CreditLineMappingView view = CreditLineMappingViews.toCreditLineMappingView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CreditLineMappingViews.toCreditLineMappingViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
