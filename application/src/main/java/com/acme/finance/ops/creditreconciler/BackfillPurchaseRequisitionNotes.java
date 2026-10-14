package com.acme.finance.ops.creditreconciler;

import com.acme.assets.v1.DepreciationLifecycleServiceGrpc;
import com.acme.assets.v1.ReinstateDepreciationRequest;
import com.acme.common.v1.PageRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.lending.v1.CountLoansRequest;
import com.acme.lending.v1.LoanApprovalServiceGrpc;
import com.acme.lending.v1.LoanQueryServiceGrpc;
import com.acme.lending.v1.RejectLoanRequest;
import com.acme.procurement.v1.PurchaseRequisitionApprovalServiceGrpc;
import com.acme.procurement.v1.RecallRfqRequest;
import com.acme.procurement.v1.RfqApprovalServiceGrpc;
import com.acme.procurement.v1.SubmitPurchaseRequisitionRequest;

/** Reads acme.procurement.v1.PurchaseRequisitionApprovalService/SubmitPurchaseRequisition and hands what it keeps to the sink of its kind. */
final class BackfillPurchaseRequisitionNotes {
    private BackfillPurchaseRequisitionNotes() {}

    /** What the job keeps of each SubmitPurchaseRequisition response. */
    record Extract(String notes, String referenceId) {}

    /** Where the job hands each row. */
    interface Sink {
        void send(Extract row);
    }

    /** Hands rows to acme.lending.v1.LoanApprovalService. */
    static final class LoanApprovalSink implements Sink {
        private final LoanApprovalServiceGrpc.LoanApprovalServiceBlockingStub stub;

        LoanApprovalSink(ChannelRegistry channels) {
            this.stub = LoanApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.lending.v1.LoanApprovalService"));
        }

        @Override
        public void send(Extract row) {
            stub.rejectLoan(RejectLoanRequest.newBuilder()
                    .setLoanId(row.referenceId())
                    .setReason(row.notes())
                    .build());
        }
    }

    /** Sends rows to acme.assets.v1.DepreciationLifecycleService. */
    static final class DepreciationLifecycleSink implements Sink {
        private final DepreciationLifecycleServiceGrpc.DepreciationLifecycleServiceBlockingStub stub;

        DepreciationLifecycleSink(ChannelRegistry channels) {
            this.stub = DepreciationLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.DepreciationLifecycleService"));
        }

        @Override
        public void send(Extract row) {
            stub.reinstateDepreciation(ReinstateDepreciationRequest.newBuilder()
                    .setDetails(ReinstateDepreciationRequest.Details.newBuilder().setReasonCode(row.referenceId()))
                    .build());
        }
    }

    /** Passes rows to acme.lending.v1.LoanQueryService. */
    static final class LoanQuerySink implements Sink {
        private final LoanQueryServiceGrpc.LoanQueryServiceBlockingStub stub;

        LoanQuerySink(ChannelRegistry channels) {
            this.stub = LoanQueryServiceGrpc.newBlockingStub(channels.lookup("acme.lending.v1.LoanQueryService"));
        }

        @Override
        public void send(Extract row) {
            stub.countLoans(CountLoansRequest.newBuilder()
                    .setPage(PageRequest.newBuilder().setPageToken(row.referenceId()))
                    .build());
        }
    }

    /** Passes rows to acme.procurement.v1.RfqApprovalService. */
    static final class RfqApprovalSink implements Sink {
        private final RfqApprovalServiceGrpc.RfqApprovalServiceBlockingStub stub;

        RfqApprovalSink(ChannelRegistry channels) {
            this.stub = RfqApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.procurement.v1.RfqApprovalService"));
        }

        @Override
        public void send(Extract row) {
            stub.recallRfq(RecallRfqRequest.newBuilder().setReason(row.referenceId()).build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = PurchaseRequisitionApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.procurement.v1.PurchaseRequisitionApprovalService"));
        var got = source.submitPurchaseRequisition(SubmitPurchaseRequisitionRequest.newBuilder().setPurchaseRequisitionId("primary-backfill-purchase-requisition-notes").build());
        Extract row = new Extract(got.getPurchaseRequisition().getNotes(), got.getOutcome().getReferenceId());
        deliverBackfillPurchaseRequisitionNotes("loan-approval", row, channels);
    }

    /** Hands a row to the sink of its kind. */
    static void deliverBackfillPurchaseRequisitionNotes(String kind, Extract row, ChannelRegistry channels) {
        Sink sink = switch (kind) {
            case "loan-approval" -> new LoanApprovalSink(channels);
            case "depreciation-lifecycle" -> new DepreciationLifecycleSink(channels);
            case "loan-query" -> new LoanQuerySink(channels);
            case "rfq-approval" -> new RfqApprovalSink(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        };
        sink.send(row);
    }
}
