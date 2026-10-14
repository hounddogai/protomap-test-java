package com.acme.finance.revrec.standaloneprice.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AdaptiveStandalonePriceWindowViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AdaptiveStandalonePriceWindow item = AdaptiveStandalonePriceWindows.newAdaptiveStandalonePriceWindow("code-248", "title-322");
        AdaptiveStandalonePriceWindowView view = AdaptiveStandalonePriceWindowViews.toAdaptiveStandalonePriceWindowView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AdaptiveStandalonePriceWindowViews.toAdaptiveStandalonePriceWindowViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
