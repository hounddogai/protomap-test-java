package com.acme.finance.leasing.renewal.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RenewalWindowViews {
    private RenewalWindowViews() {}

    public static RenewalWindowView toRenewalWindowView(RenewalWindow item) {
        return new RenewalWindowView(
                item.getCode(),
                Text.truncate(item.getName(), 40),
                Integer.toString(item.getLimit()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RenewalWindowView> toRenewalWindowViews(List<RenewalWindow> items) {
        List<RenewalWindowView> views = new ArrayList<>();
        for (RenewalWindow item : items) {
            views.add(toRenewalWindowView(item));
        }
        return views;
    }

    public static double sumRenewalWindowView(RenewalWindowView view) {
        int parsedLimit = Integer.parseInt(view.limitText());
        double parsedRate = Double.parseDouble(view.rate());
        return (double) parsedLimit + parsedRate;
    }
}
