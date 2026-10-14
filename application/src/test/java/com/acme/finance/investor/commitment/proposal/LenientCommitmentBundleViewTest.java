package com.acme.finance.investor.commitment.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LenientCommitmentBundleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LenientCommitmentBundle item = LenientCommitmentBundles.newLenientCommitmentBundle("code-860", "label-857");
        LenientCommitmentBundleView view = LenientCommitmentBundleViews.toLenientCommitmentBundleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LenientCommitmentBundleViews.toLenientCommitmentBundleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
