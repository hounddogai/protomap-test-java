package com.acme.finance.spendctl.spendlimit.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SpendLimitManifestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SpendLimitManifest item = SpendLimitManifests.newSpendLimitManifest("code-630", "label-145");
        SpendLimitManifestView view = SpendLimitManifestViews.toSpendLimitManifestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SpendLimitManifestViews.toSpendLimitManifestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
