package com.acme.finance.fpna.variance.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RollingVarianceDraftViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RollingVarianceDraft item = RollingVarianceDrafts.newRollingVarianceDraft("code-118", "name-541");
        RollingVarianceDraftView view = RollingVarianceDraftViews.toRollingVarianceDraftView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RollingVarianceDraftViews.toRollingVarianceDraftViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
