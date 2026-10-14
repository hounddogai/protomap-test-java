package com.acme.finance.regreport.statutoryreturn.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StatutoryReturnRequestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StatutoryReturnRequest item = StatutoryReturnRequests.newStatutoryReturnRequest("code-905", "label-635");
        StatutoryReturnRequestView view = StatutoryReturnRequestViews.toStatutoryReturnRequestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StatutoryReturnRequestViews.toStatutoryReturnRequestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
