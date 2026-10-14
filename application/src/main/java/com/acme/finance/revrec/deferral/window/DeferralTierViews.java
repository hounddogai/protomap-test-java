package com.acme.finance.revrec.deferral.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DeferralTierViews {
    private DeferralTierViews() {}

    public static DeferralTierView toDeferralTierView(DeferralTier item) {
        return new DeferralTierView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                Text.truncate(item.getGlAccount(), 64),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Integer.toString(item.getSequence()),
                item.getChannel(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DeferralTierView> toDeferralTierViews(List<DeferralTier> items) {
        List<DeferralTierView> views = new ArrayList<>();
        for (DeferralTier item : items) {
            views.add(toDeferralTierView(item));
        }
        return views;
    }

    public static double sumDeferralTierView(DeferralTierView view) {
        double parsedAmount = Double.parseDouble(view.amount());
        int parsedSequence = Integer.parseInt(view.sequenceText());
        return parsedAmount + (double) parsedSequence;
    }
}
