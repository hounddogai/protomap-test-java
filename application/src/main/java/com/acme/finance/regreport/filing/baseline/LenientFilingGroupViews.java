package com.acme.finance.regreport.filing.baseline;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientFilingGroupViews {
    private LenientFilingGroupViews() {}

    public static LenientFilingGroupView toLenientFilingGroupView(LenientFilingGroup item) {
        return new LenientFilingGroupView(
                Text.truncate(item.getCode(), 80),
                item.getTitle(),
                Integer.toString(item.getGraceDays()),
                Integer.toString(item.getPriority()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                item.getChannel(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientFilingGroupView> toLenientFilingGroupViews(List<LenientFilingGroup> items) {
        List<LenientFilingGroupView> views = new ArrayList<>();
        for (LenientFilingGroup item : items) {
            views.add(toLenientFilingGroupView(item));
        }
        return views;
    }

    public static double sumLenientFilingGroupView(LenientFilingGroupView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        int parsedPriority = Integer.parseInt(view.priorityText());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return (double) parsedGraceDays + (double) parsedPriority + parsedInterestRate;
    }
}
