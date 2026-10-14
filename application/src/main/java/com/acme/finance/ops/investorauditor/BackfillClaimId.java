package com.acme.finance.ops.investorauditor;

import com.acme.finance.platform.ChannelRegistry;
import com.acme.insurance.v1.ClaimLifecycleServiceGrpc;
import com.acme.insurance.v1.ReinstateClaimRequest;
import com.acme.labeling.v1.BrowseLabelingTasksRequest;
import com.acme.labeling.v1.LabelingTaskQueryServiceGrpc;
import com.acme.payroll.v1.PayRun;
import com.acme.payroll.v1.PayRunValidationServiceGrpc;
import com.acme.payroll.v1.ValidatePayRunRequest;
import com.acme.procurement.v1.GoodsReceipt;
import com.acme.procurement.v1.GoodsReceiptLifecycleServiceGrpc;
import com.acme.procurement.v1.ScheduleGoodsReceiptExpiryRequest;

/** Reads acme.insurance.v1.ClaimLifecycleService/ReinstateClaim and hands what it keeps to the sink of its kind. */
final class BackfillClaimId {
    private BackfillClaimId() {}

    /** What the job keeps of each ReinstateClaim response. */
    record Row(String claimId, String status) {}

    /** Where the job hands each row. */
    interface Sink {
        void deliver(Row row);
    }

    /** Passes rows to acme.labeling.v1.LabelingTaskQueryService. */
    static final class LabelingTaskQuerySink implements Sink {
        private final LabelingTaskQueryServiceGrpc.LabelingTaskQueryServiceBlockingStub stub;

        LabelingTaskQuerySink(ChannelRegistry channels) {
            this.stub = LabelingTaskQueryServiceGrpc.newBlockingStub(channels.lookup("acme.labeling.v1.LabelingTaskQueryService"));
        }

        @Override
        public void deliver(Row row) {
            stub.browseLabelingTasks(BrowseLabelingTasksRequest.newBuilder()
                    .setFilter(BrowseLabelingTasksRequest.Filter.newBuilder().setOwnerId(row.status()))
                    .build());
        }
    }

    /** Hands rows to acme.procurement.v1.GoodsReceiptLifecycleService. */
    static final class GoodsReceiptLifecycleSink implements Sink {
        private final GoodsReceiptLifecycleServiceGrpc.GoodsReceiptLifecycleServiceBlockingStub stub;

        GoodsReceiptLifecycleSink(ChannelRegistry channels) {
            this.stub = GoodsReceiptLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.procurement.v1.GoodsReceiptLifecycleService"));
        }

        @Override
        public void deliver(Row row) {
            stub.scheduleGoodsReceiptExpiry(ScheduleGoodsReceiptExpiryRequest.newBuilder()
                    .setDetails(ScheduleGoodsReceiptExpiryRequest.Details.newBuilder().setInitiatedBy(row.status()))
                    .setGoodsReceipt(GoodsReceipt.newBuilder().setNumber(row.claimId()))
                    .build());
        }
    }

    /** Writes rows to acme.payroll.v1.PayRunValidationService. */
    static final class PayRunValidationSink implements Sink {
        private final PayRunValidationServiceGrpc.PayRunValidationServiceBlockingStub stub;

        PayRunValidationSink(ChannelRegistry channels) {
            this.stub = PayRunValidationServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.PayRunValidationService"));
        }

        @Override
        public void deliver(Row row) {
            stub.validatePayRun(ValidatePayRunRequest.newBuilder()
                    .setPayRun(PayRun.newBuilder().setNotes(row.claimId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = ClaimLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.ClaimLifecycleService"));
        var found = source.reinstateClaim(ReinstateClaimRequest.newBuilder().setClaimId("primary-backfill-claim-id").build());
        Row row = new Row(found.getClaim().getClaimId(), found.getOutcome().getStatus());
        deliverBackfillClaimId("goods-receipt-lifecycle", row, channels);
    }

    /** Hands a row to the sink of its kind. */
    static void deliverBackfillClaimId(String kind, Row row, ChannelRegistry channels) {
        Sink sink = null;
        switch (kind) {
            case "labeling-task-query" -> sink = new LabelingTaskQuerySink(channels);
            case "goods-receipt-lifecycle" -> sink = new GoodsReceiptLifecycleSink(channels);
            case "pay-run-validation" -> sink = new PayRunValidationSink(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        }
        sink.deliver(row);
    }
}
