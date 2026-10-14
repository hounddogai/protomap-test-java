package com.acme.finance.credit.limitbreach.group;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LimitBreachGroupViews {
    private LimitBreachGroupViews() {}

    public static LimitBreachGroupView toLimitBreachGroupView(LimitBreachGroup item) {
        return new LimitBreachGroupView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                Integer.toString(item.getRevision()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Text.truncate(item.getSegment(), 40),
                Integer.toString(item.getVersion()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LimitBreachGroupView> toLimitBreachGroupViews(List<LimitBreachGroup> items) {
        List<LimitBreachGroupView> views = new ArrayList<>();
        for (LimitBreachGroup item : items) {
            views.add(toLimitBreachGroupView(item));
        }
        return views;
    }

    public static double sumLimitBreachGroupView(LimitBreachGroupView view) {
        int parsedRevision = Integer.parseInt(view.revisionText());
        double parsedRatio = Double.parseDouble(view.ratio());
        int parsedVersion = Integer.parseInt(view.versionText());
        return (double) parsedRevision + parsedRatio + (double) parsedVersion;
    }
}
