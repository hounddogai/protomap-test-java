package com.acme.finance.closeops.consolidation.digest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ConsolidationAllocationViews {
    private ConsolidationAllocationViews() {}

    public static ConsolidationAllocationView toConsolidationAllocationView(ConsolidationAllocation item) {
        return new ConsolidationAllocationView(
                item.getCode(),
                item.getTitle(),
                item.getCostCenter(),
                Integer.toString(item.getSequence()),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ConsolidationAllocationView> toConsolidationAllocationViews(List<ConsolidationAllocation> items) {
        List<ConsolidationAllocationView> views = new ArrayList<>();
        for (ConsolidationAllocation item : items) {
            views.add(toConsolidationAllocationView(item));
        }
        return views;
    }

    public static double sumConsolidationAllocationView(ConsolidationAllocationView view) {
        int parsedSequence = Integer.parseInt(view.sequenceText());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        return (double) parsedSequence + (double) parsedValueDate;
    }
}
