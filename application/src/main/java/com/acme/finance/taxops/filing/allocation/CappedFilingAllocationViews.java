package com.acme.finance.taxops.filing.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedFilingAllocationViews {
    private CappedFilingAllocationViews() {}

    public static CappedFilingAllocationView toCappedFilingAllocationView(CappedFilingAllocation item) {
        return new CappedFilingAllocationView(
                item.getCode(),
                Text.truncate(item.getTitle(), 64),
                item.getReviewer(),
                item.getCategory(),
                Integer.toString(item.getAttempts()),
                item.getCounterparty(),
                Integer.toString(item.getPriority()),
                Text.truncate(item.getChecksum(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedFilingAllocationView> toCappedFilingAllocationViews(List<CappedFilingAllocation> items) {
        List<CappedFilingAllocationView> views = new ArrayList<>();
        for (CappedFilingAllocation item : items) {
            views.add(toCappedFilingAllocationView(item));
        }
        return views;
    }

    public static double sumCappedFilingAllocationView(CappedFilingAllocationView view) {
        int parsedAttempts = Integer.parseInt(view.attemptsText());
        int parsedPriority = Integer.parseInt(view.priority());
        return (double) parsedAttempts + (double) parsedPriority;
    }
}
