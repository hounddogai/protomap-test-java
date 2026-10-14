package com.acme.finance.revrec.contract.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LenientContractBundleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LenientContractBundle item = LenientContractBundles.newLenientContractBundle("code-784", "label-594");
        LenientContractBundleView view = LenientContractBundleViews.toLenientContractBundleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LenientContractBundleViews.toLenientContractBundleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
