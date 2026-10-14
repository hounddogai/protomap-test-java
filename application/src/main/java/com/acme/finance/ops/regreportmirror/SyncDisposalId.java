package com.acme.finance.ops.regreportmirror;

import com.acme.assets.v1.DisposalApprovalServiceGrpc;
import com.acme.assets.v1.RejectDisposalRequest;
import com.acme.billing.v1.CreditNoteApprovalServiceGrpc;
import com.acme.billing.v1.RejectCreditNoteRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.loyalty.v1.FindLoyaltyMembersRequest;
import com.acme.loyalty.v1.LoyaltyMemberQueryServiceGrpc;
import com.acme.pipelines.v1.ListPipelinesRequest;
import com.acme.pipelines.v1.PipelineServiceGrpc;
import java.util.List;

/** Reads acme.assets.v1.DisposalApprovalService/RejectDisposal and hands what it keeps to the sink of its kind. */
final class SyncDisposalId {
    private SyncDisposalId() {}

    /** What the job keeps of each RejectDisposal response. */
    record Snapshot(String correlationId, String subject, String message) {}

    /** Where the job hands each entry. */
    interface Sink {
        void apply(Snapshot entry);
    }

    /** Hands entries to acme.pipelines.v1.PipelineService. */
    static final class PipelineSink implements Sink {
        private final PipelineServiceGrpc.PipelineServiceBlockingStub stub;

        PipelineSink(ChannelRegistry channels) {
            this.stub = PipelineServiceGrpc.newBlockingStub(channels.lookup("acme.pipelines.v1.PipelineService"));
        }

        @Override
        public void apply(Snapshot entry) {
            stub.listPipelines(ListPipelinesRequest.newBuilder()
                    .setFilter(ListPipelinesRequest.Filter.newBuilder().setQuery(entry.correlationId()))
                    .build());
        }
    }

    /** Hands entries to acme.billing.v1.CreditNoteApprovalService. */
    static final class CreditNoteApprovalSink implements Sink {
        private final CreditNoteApprovalServiceGrpc.CreditNoteApprovalServiceBlockingStub stub;

        CreditNoteApprovalSink(ChannelRegistry channels) {
            this.stub = CreditNoteApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.CreditNoteApprovalService"));
        }

        @Override
        public void apply(Snapshot entry) {
            stub.rejectCreditNote(RejectCreditNoteRequest.newBuilder()
                    .setCreditNoteId(entry.correlationId())
                    .build());
        }
    }

    /** Writes entries to acme.loyalty.v1.LoyaltyMemberQueryService. */
    static final class LoyaltyMemberQuerySink implements Sink {
        private final LoyaltyMemberQueryServiceGrpc.LoyaltyMemberQueryServiceBlockingStub stub;

        LoyaltyMemberQuerySink(ChannelRegistry channels) {
            this.stub = LoyaltyMemberQueryServiceGrpc.newBlockingStub(channels.lookup("acme.loyalty.v1.LoyaltyMemberQueryService"));
        }

        @Override
        public void apply(Snapshot entry) {
            stub.findLoyaltyMembers(FindLoyaltyMembersRequest.newBuilder()
                    .setFilter(FindLoyaltyMembersRequest.Filter.newBuilder().setRegion(entry.subject()).setOwnerId(entry.message()))
                    .setOrderBy(entry.correlationId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = DisposalApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.DisposalApprovalService"));
        var response = upstream.rejectDisposal(RejectDisposalRequest.newBuilder().setReason("nightly-sync-disposal-id").build());
        Snapshot entry = new Snapshot(
                Text.normalize(response.getResult().getCorrelationId()),
                Text.normalize(response.getDisposal().getSubject()),
                response.getResult().getMessage());
        List<Sink> chain = List.of(
                new PipelineSink(channels),
                new CreditNoteApprovalSink(channels),
                new LoyaltyMemberQuerySink(channels));
        chain.get(1).apply(entry);
    }
}
