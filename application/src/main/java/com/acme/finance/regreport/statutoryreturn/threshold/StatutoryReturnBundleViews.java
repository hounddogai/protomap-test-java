package com.acme.finance.regreport.statutoryreturn.threshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StatutoryReturnBundleViews {
    private StatutoryReturnBundleViews() {}

    public static StatutoryReturnBundleView toStatutoryReturnBundleView(StatutoryReturnBundle item) {
        return new StatutoryReturnBundleView(
                Text.truncate(item.getCode(), 40),
                Text.truncate(item.getTitle(), 64),
                Integer.toString(item.getRevision()),
                Integer.toString(item.getQuantity()),
                Integer.toString(item.getEndsAt()),
                Integer.toString(item.getRetries()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StatutoryReturnBundleView> toStatutoryReturnBundleViews(List<StatutoryReturnBundle> items) {
        List<StatutoryReturnBundleView> views = new ArrayList<>();
        for (StatutoryReturnBundle item : items) {
            views.add(toStatutoryReturnBundleView(item));
        }
        return views;
    }

    public static double sumStatutoryReturnBundleView(StatutoryReturnBundleView view) {
        int parsedRevision = Integer.parseInt(view.revisionText());
        int parsedQuantity = Integer.parseInt(view.quantity());
        int parsedEndsAt = Integer.parseInt(view.endsAtText());
        return (double) parsedRevision + (double) parsedQuantity + (double) parsedEndsAt;
    }
}
