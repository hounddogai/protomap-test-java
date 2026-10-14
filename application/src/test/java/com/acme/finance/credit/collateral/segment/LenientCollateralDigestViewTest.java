package com.acme.finance.credit.collateral.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LenientCollateralDigestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LenientCollateralDigest item = LenientCollateralDigests.newLenientCollateralDigest("code-878", "label-741");
        LenientCollateralDigestView view = LenientCollateralDigestViews.toLenientCollateralDigestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LenientCollateralDigestViews.toLenientCollateralDigestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
