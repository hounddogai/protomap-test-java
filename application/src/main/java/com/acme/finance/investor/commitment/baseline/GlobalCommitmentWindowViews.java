package com.acme.finance.investor.commitment.baseline;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalCommitmentWindowViews {
    private GlobalCommitmentWindowViews() {}

    public static GlobalCommitmentWindowView toGlobalCommitmentWindowView(GlobalCommitmentWindow item) {
        return new GlobalCommitmentWindowView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getQuantity()),
                item.getExternalRef(),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Integer.toString(item.getAttempts()),
                Integer.toString(item.getLimit()),
                item.getLocale(),
                Text.truncate(item.getEntityCode(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalCommitmentWindowView> toGlobalCommitmentWindowViews(List<GlobalCommitmentWindow> items) {
        List<GlobalCommitmentWindowView> views = new ArrayList<>();
        for (GlobalCommitmentWindow item : items) {
            views.add(toGlobalCommitmentWindowView(item));
        }
        return views;
    }

    public static double sumGlobalCommitmentWindowView(GlobalCommitmentWindowView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        int parsedAttempts = Integer.parseInt(view.attemptsText());
        return (double) parsedQuantity + parsedCeiling + (double) parsedAttempts;
    }
}
