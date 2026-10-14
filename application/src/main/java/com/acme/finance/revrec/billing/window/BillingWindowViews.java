package com.acme.finance.revrec.billing.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BillingWindowViews {
    private BillingWindowViews() {}

    public static BillingWindowView toBillingWindowView(BillingWindow item) {
        return new BillingWindowView(
                Text.truncate(item.getCode(), 120),
                item.getTitle(),
                Text.truncate(item.getEntityCode(), 120),
                Text.truncate(item.getNotes(), 40),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BillingWindowView> toBillingWindowViews(List<BillingWindow> items) {
        List<BillingWindowView> views = new ArrayList<>();
        for (BillingWindow item : items) {
            views.add(toBillingWindowView(item));
        }
        return views;
    }

    public static double sumBillingWindowView(BillingWindowView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return parsedInterestRate;
    }
}
