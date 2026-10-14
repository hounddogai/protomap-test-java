package com.acme.finance.fpna.variance.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DefaultVarianceEntryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DefaultVarianceEntry item = DefaultVarianceEntries.newDefaultVarianceEntry("code-814", "title-780");
        DefaultVarianceEntryView view = DefaultVarianceEntryViews.toDefaultVarianceEntryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DefaultVarianceEntryViews.toDefaultVarianceEntryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
