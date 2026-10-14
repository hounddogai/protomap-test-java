package com.acme.finance.credit.limitbreach.digest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LimitBreachDigestViews {
    private LimitBreachDigestViews() {}

    public static LimitBreachDigestView toLimitBreachDigestView(LimitBreachDigest item) {
        return new LimitBreachDigestView(
                item.getCode(),
                Text.truncate(item.getLabel(), 64),
                String.valueOf(item.isActive()),
                Integer.toString(item.getValueDate()),
                item.getName(),
                Text.truncate(item.getExternalRef(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LimitBreachDigestView> toLimitBreachDigestViews(List<LimitBreachDigest> items) {
        List<LimitBreachDigestView> views = new ArrayList<>();
        for (LimitBreachDigest item : items) {
            views.add(toLimitBreachDigestView(item));
        }
        return views;
    }

    public static double sumLimitBreachDigestView(LimitBreachDigestView view) {
        int parsedValueDate = Integer.parseInt(view.valueDate());
        return (double) parsedValueDate;
    }
}
