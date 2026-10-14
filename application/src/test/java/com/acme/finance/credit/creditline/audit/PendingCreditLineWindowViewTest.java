package com.acme.finance.credit.creditline.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PendingCreditLineWindowViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PendingCreditLineWindow item = PendingCreditLineWindows.newPendingCreditLineWindow("code-500", "title-521");
        PendingCreditLineWindowView view = PendingCreditLineWindowViews.toPendingCreditLineWindowView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PendingCreditLineWindowViews.toPendingCreditLineWindowViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
