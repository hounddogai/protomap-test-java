package com.acme.finance.credit.exposure.exposuresnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PendingExposureTargetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PendingExposureTarget item = PendingExposureTargets.newPendingExposureTarget("code-329", "title-643");
        PendingExposureTargetView view = PendingExposureTargetViews.toPendingExposureTargetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PendingExposureTargetViews.toPendingExposureTargetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
