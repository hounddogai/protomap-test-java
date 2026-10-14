package com.acme.finance.credit.creditline.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CreditLineTierViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CreditLineTier item = CreditLineTiers.newCreditLineTier("code-641", "label-738");
        CreditLineTierView view = CreditLineTierViews.toCreditLineTierView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CreditLineTierViews.toCreditLineTierViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
