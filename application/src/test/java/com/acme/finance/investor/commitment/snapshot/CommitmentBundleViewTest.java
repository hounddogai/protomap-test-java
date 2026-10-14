package com.acme.finance.investor.commitment.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CommitmentBundleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CommitmentBundle item = CommitmentBundles.newCommitmentBundle("code-988", "name-832");
        CommitmentBundleView view = CommitmentBundleViews.toCommitmentBundleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CommitmentBundleViews.toCommitmentBundleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
