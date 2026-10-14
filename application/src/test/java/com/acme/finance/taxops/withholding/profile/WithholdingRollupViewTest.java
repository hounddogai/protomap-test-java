package com.acme.finance.taxops.withholding.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WithholdingRollupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WithholdingRollup item = WithholdingRollups.newWithholdingRollup("code-277", "title-61");
        WithholdingRollupView view = WithholdingRollupViews.toWithholdingRollupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WithholdingRollupViews.toWithholdingRollupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
