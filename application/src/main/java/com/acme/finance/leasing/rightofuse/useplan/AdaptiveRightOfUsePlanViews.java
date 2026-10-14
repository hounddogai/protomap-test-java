package com.acme.finance.leasing.rightofuse.useplan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveRightOfUsePlanViews {
    private AdaptiveRightOfUsePlanViews() {}

    public static AdaptiveRightOfUsePlanView toAdaptiveRightOfUsePlanView(AdaptiveRightOfUsePlan item) {
        return new AdaptiveRightOfUsePlanView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Integer.toString(item.getLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveRightOfUsePlanView> toAdaptiveRightOfUsePlanViews(List<AdaptiveRightOfUsePlan> items) {
        List<AdaptiveRightOfUsePlanView> views = new ArrayList<>();
        for (AdaptiveRightOfUsePlan item : items) {
            views.add(toAdaptiveRightOfUsePlanView(item));
        }
        return views;
    }

    public static double sumAdaptiveRightOfUsePlanView(AdaptiveRightOfUsePlanView view) {
        double parsedRate = Double.parseDouble(view.rate());
        double parsedDiscount = Double.parseDouble(view.discount());
        int parsedLimit = Integer.parseInt(view.limitText());
        return parsedRate + parsedDiscount + (double) parsedLimit;
    }
}
