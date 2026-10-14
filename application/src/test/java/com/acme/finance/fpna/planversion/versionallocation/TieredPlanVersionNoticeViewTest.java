package com.acme.finance.fpna.planversion.versionallocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TieredPlanVersionNoticeViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TieredPlanVersionNotice item = TieredPlanVersionNotices.newTieredPlanVersionNotice("code-879", "title-532");
        TieredPlanVersionNoticeView view = TieredPlanVersionNoticeViews.toTieredPlanVersionNoticeView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TieredPlanVersionNoticeViews.toTieredPlanVersionNoticeViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
