package com.acme.finance.spendctl.spendlimit.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SpendLimitDigestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SpendLimitDigest item = SpendLimitDigests.newSpendLimitDigest("code-718", "name-748");
        SpendLimitDigestView view = SpendLimitDigestViews.toSpendLimitDigestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SpendLimitDigestViews.toSpendLimitDigestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
