package com.acme.finance.closeops.periodclose.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PeriodCloseDigestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PeriodCloseDigest item = PeriodCloseDigests.newPeriodCloseDigest("code-477", "label-91");
        PeriodCloseDigestView view = PeriodCloseDigestViews.toPeriodCloseDigestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PeriodCloseDigestViews.toPeriodCloseDigestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
