package com.acme.finance.regreport.statutoryreturn.proposal;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StatutoryReturnProposalViews {
    private StatutoryReturnProposalViews() {}

    public static StatutoryReturnProposalView toStatutoryReturnProposalView(StatutoryReturnProposal item) {
        return new StatutoryReturnProposalView(
                Text.truncate(item.getCode(), 40),
                item.getTitle(),
                item.getSource(),
                Integer.toString(item.getCapacity()),
                item.getTimezone(),
                item.getChecksum(),
                Text.truncate(item.getFiscalPeriod(), 64),
                item.getCurrency(),
                Integer.toString(item.getUpdatedAt()),
                Integer.toString(item.getLimit()),
                item.getEntityCode(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StatutoryReturnProposalView> toStatutoryReturnProposalViews(List<StatutoryReturnProposal> items) {
        List<StatutoryReturnProposalView> views = new ArrayList<>();
        for (StatutoryReturnProposal item : items) {
            views.add(toStatutoryReturnProposalView(item));
        }
        return views;
    }

    public static double sumStatutoryReturnProposalView(StatutoryReturnProposalView view) {
        int parsedCapacity = Integer.parseInt(view.capacity());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        int parsedLimit = Integer.parseInt(view.limit());
        return (double) parsedCapacity + (double) parsedUpdatedAt + (double) parsedLimit;
    }
}
