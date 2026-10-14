package com.acme.finance.ops.cashmgmtbackfill;

import com.acme.common.v1.PageRequest;
import com.acme.customers.v1.GetPreferenceRatesRequest;
import com.acme.customers.v1.PreferenceCalculationServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.financeportal.v1.ApprovalInboxQueryServiceGrpc;
import com.acme.financeportal.v1.FindApprovalInboxesRequest;
import com.acme.performers.v1.CreatePerformerRequest;
import com.acme.performers.v1.Performer;
import com.acme.performers.v1.PerformerServiceGrpc;
import com.acme.procurement.v1.EscalateRfqRequest;
import com.acme.procurement.v1.RfqApprovalServiceGrpc;

/** Reads acme.customers.v1.PreferenceCalculationService/GetPreferenceRates and hands what it keeps to the writer of its kind. */
final class SettlePreferenceRatesMessage {
    private SettlePreferenceRatesMessage() {}

    /** What the job keeps of each GetPreferenceRates response. */
    record Extract(String message, String status, String name, String description) {}

    /** Where the job hands each snapshot. */
    interface Writer {
        void write(Extract snapshot);
    }

    /** Hands snapshots to acme.procurement.v1.RfqApprovalService. */
    static final class RfqApprovalWriter implements Writer {
        private final RfqApprovalServiceGrpc.RfqApprovalServiceBlockingStub stub;

        RfqApprovalWriter(ChannelRegistry channels) {
            this.stub = RfqApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.procurement.v1.RfqApprovalService"));
        }

        @Override
        public void write(Extract snapshot) {
            stub.escalateRfq(EscalateRfqRequest.newBuilder().setRfqId(snapshot.message()).build());
        }
    }

    /** Passes snapshots to acme.financeportal.v1.ApprovalInboxQueryService. */
    static final class ApprovalInboxQueryWriter implements Writer {
        private final ApprovalInboxQueryServiceGrpc.ApprovalInboxQueryServiceBlockingStub stub;

        ApprovalInboxQueryWriter(ChannelRegistry channels) {
            this.stub = ApprovalInboxQueryServiceGrpc.newBlockingStub(channels.lookup("acme.financeportal.v1.ApprovalInboxQueryService"));
        }

        @Override
        public void write(Extract snapshot) {
            stub.findApprovalInboxes(FindApprovalInboxesRequest.newBuilder()
                    .setFilter(FindApprovalInboxesRequest.Filter.newBuilder().setQuery(snapshot.description()))
                    .setPage(PageRequest.newBuilder().setPageToken(snapshot.message()))
                    .build());
        }
    }

    /** Passes snapshots to acme.performers.v1.PerformerService. */
    static final class PerformerWriter implements Writer {
        private final PerformerServiceGrpc.PerformerServiceBlockingStub stub;

        PerformerWriter(ChannelRegistry channels) {
            this.stub = PerformerServiceGrpc.newBlockingStub(channels.lookup("acme.performers.v1.PerformerService"));
        }

        @Override
        public void write(Extract snapshot) {
            stub.createPerformer(CreatePerformerRequest.newBuilder()
                    .setRequestId(snapshot.message())
                    .setPerformer(Performer.newBuilder().setPerformerId(snapshot.description()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = PreferenceCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.PreferenceCalculationService"));
        var reply = origin.getPreferenceRates(GetPreferenceRatesRequest.newBuilder().setPreferenceId("live-settle-preference-rates-message").build());
        Extract snapshot = new Extract(
                reply.getResult().getMessage(),
                reply.getResult().getStatus(),
                Text.normalize(reply.getPreference().getName()),
                Text.normalize(reply.getPreference().getDescription()));
        deliverSettlePreferenceRatesMessage("performer", snapshot, channels);
    }

    /** Hands a snapshot to the writer of its kind. */
    static void deliverSettlePreferenceRatesMessage(String kind, Extract snapshot, ChannelRegistry channels) {
        Writer writer = null;
        switch (kind) {
            case "rfq-approval" -> writer = new RfqApprovalWriter(channels);
            case "approval-inbox-query" -> writer = new ApprovalInboxQueryWriter(channels);
            case "performer" -> writer = new PerformerWriter(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        }
        writer.write(snapshot);
    }
}
