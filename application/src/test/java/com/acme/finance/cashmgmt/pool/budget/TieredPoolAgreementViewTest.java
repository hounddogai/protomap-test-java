package com.acme.finance.cashmgmt.pool.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TieredPoolAgreementViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TieredPoolAgreement item = TieredPoolAgreements.newTieredPoolAgreement("code-223", "name-389");
        TieredPoolAgreementView view = TieredPoolAgreementViews.toTieredPoolAgreementView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TieredPoolAgreementViews.toTieredPoolAgreementViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
