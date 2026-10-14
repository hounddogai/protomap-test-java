package com.acme.finance.taxops.withholding.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WithholdingWindowViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WithholdingWindow item = WithholdingWindows.newWithholdingWindow("code-641", "title-533");
        WithholdingWindowView view = WithholdingWindowViews.toWithholdingWindowView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WithholdingWindowViews.toWithholdingWindowViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
