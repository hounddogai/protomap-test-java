package com.acme.finance.credit.collateral.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CollateralNoticeViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CollateralNotice item = CollateralNotices.newCollateralNotice("code-612", "label-117");
        CollateralNoticeView view = CollateralNoticeViews.toCollateralNoticeView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CollateralNoticeViews.toCollateralNoticeViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
