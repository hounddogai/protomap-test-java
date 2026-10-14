package com.acme.finance.spendctl.spendlimit.proposal;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimarySpendLimitTargetViews {
    private PrimarySpendLimitTargetViews() {}

    public static PrimarySpendLimitTargetView toPrimarySpendLimitTargetView(PrimarySpendLimitTarget item) {
        return new PrimarySpendLimitTargetView(
                Text.truncate(item.getCode(), 64),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.valueOf(item.isVisible()),
                item.getCountry(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimarySpendLimitTargetView> toPrimarySpendLimitTargetViews(List<PrimarySpendLimitTarget> items) {
        List<PrimarySpendLimitTargetView> views = new ArrayList<>();
        for (PrimarySpendLimitTarget item : items) {
            views.add(toPrimarySpendLimitTargetView(item));
        }
        return views;
    }

    public static double sumPrimarySpendLimitTargetView(PrimarySpendLimitTargetView view) {
        double parsedBudget = Double.parseDouble(view.budget());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return parsedBudget + parsedInterestRate;
    }
}
