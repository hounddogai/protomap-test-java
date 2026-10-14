package com.acme.finance.revrec.standaloneprice.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StandalonePriceDigestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StandalonePriceDigest item = StandalonePriceDigests.newStandalonePriceDigest("code-929", "name-276");
        StandalonePriceDigestView view = StandalonePriceDigestViews.toStandalonePriceDigestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StandalonePriceDigestViews.toStandalonePriceDigestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
