package com.acme.finance.taxops.nexus.proposal;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class NexusProposalViews {
    private NexusProposalViews() {}

    public static NexusProposalView toNexusProposalView(NexusProposal item) {
        return new NexusProposalView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getTitle(), 64),
                Text.truncate(item.getFiscalPeriod(), 80),
                Text.truncate(item.getRegion(), 120),
                Integer.toString(item.getSequence()),
                Integer.toString(item.getBatchSize()),
                Integer.toString(item.getGraceDays()),
                Integer.toString(item.getLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<NexusProposalView> toNexusProposalViews(List<NexusProposal> items) {
        List<NexusProposalView> views = new ArrayList<>();
        for (NexusProposal item : items) {
            views.add(toNexusProposalView(item));
        }
        return views;
    }

    public static double sumNexusProposalView(NexusProposalView view) {
        int parsedSequence = Integer.parseInt(view.sequence());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        return (double) parsedSequence + (double) parsedBatchSize + (double) parsedGraceDays;
    }
}
