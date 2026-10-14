package com.acme.finance.leasing.lease.leaserollup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LeaseCycleViews {
    private LeaseCycleViews() {}

    public static LeaseCycleView toLeaseCycleView(LeaseCycle item) {
        return new LeaseCycleView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Integer.toString(item.getAttempts()),
                Text.truncate(item.getReviewer(), 40),
                item.getChannel(),
                Integer.toString(item.getSequence()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LeaseCycleView> toLeaseCycleViews(List<LeaseCycle> items) {
        List<LeaseCycleView> views = new ArrayList<>();
        for (LeaseCycle item : items) {
            views.add(toLeaseCycleView(item));
        }
        return views;
    }

    public static double sumLeaseCycleView(LeaseCycleView view) {
        double parsedPrincipal = Double.parseDouble(view.principalText());
        int parsedAttempts = Integer.parseInt(view.attemptsText());
        int parsedSequence = Integer.parseInt(view.sequence());
        return parsedPrincipal + (double) parsedAttempts + (double) parsedSequence;
    }
}
