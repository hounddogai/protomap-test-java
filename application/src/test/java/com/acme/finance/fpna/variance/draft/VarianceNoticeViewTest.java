package com.acme.finance.fpna.variance.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class VarianceNoticeViewTest {
    @Test
    void showsTheStatusInCapitals() {
        VarianceNotice item = VarianceNotices.newVarianceNotice("code-572", "title-979");
        VarianceNoticeView view = VarianceNoticeViews.toVarianceNoticeView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, VarianceNoticeViews.toVarianceNoticeViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
