package com.acme.finance.ops.taxopsrelay;

import com.acme.finance.platform.ChannelRegistry;
import com.acme.invoicing.v1.InspectInvoiceBatchWorkflowRequest;
import com.acme.invoicing.v1.InvoiceBatchWorkflowServiceGrpc;
import com.acme.payroll.v1.PayRunQueryServiceGrpc;
import com.acme.payroll.v1.PeekPayRunRequest;
import com.acme.ratelimiting.v1.CloneRateLimitRequest;
import com.acme.ratelimiting.v1.RateLimit;
import com.acme.ratelimiting.v1.RateLimitServiceGrpc;

/** Reads acme.payroll.v1.PayRunQueryService/PeekPayRun and hands what it keeps to the destination of its kind. */
final class BackfillPayRunNotes {
    private BackfillPayRunNotes() {}

    /** What the job keeps of each PeekPayRun response. */
    record Snapshot(String notes, String status) {}

    /** Where the job hands each row. */
    interface Destination {
        void deliver(Snapshot row);
    }

    /** Writes rows to acme.invoicing.v1.InvoiceBatchWorkflowService. */
    static final class InvoiceBatchWorkflowDestination implements Destination {
        private final InvoiceBatchWorkflowServiceGrpc.InvoiceBatchWorkflowServiceBlockingStub stub;

        InvoiceBatchWorkflowDestination(ChannelRegistry channels) {
            this.stub = InvoiceBatchWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.invoicing.v1.InvoiceBatchWorkflowService"));
        }

        @Override
        public void deliver(Snapshot row) {
            stub.inspectInvoiceBatchWorkflow(InspectInvoiceBatchWorkflowRequest.newBuilder()
                    .setInvoiceBatchId(row.status())
                    .build());
        }
    }

    /** Sends rows to acme.ratelimiting.v1.RateLimitService. */
    static final class RateLimitDestination implements Destination {
        private final RateLimitServiceGrpc.RateLimitServiceBlockingStub stub;

        RateLimitDestination(ChannelRegistry channels) {
            this.stub = RateLimitServiceGrpc.newBlockingStub(channels.lookup("acme.ratelimiting.v1.RateLimitService"));
        }

        @Override
        public void deliver(Snapshot row) {
            stub.cloneRateLimit(CloneRateLimitRequest.newBuilder()
                    .setRateLimit(RateLimit.newBuilder().setName(row.notes()).setDescription(row.status()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = PayRunQueryServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.PayRunQueryService"));
        var got = reader.peekPayRun(PeekPayRunRequest.newBuilder().setPayRunId("live-backfill-pay-run-notes").build());
        Snapshot row = new Snapshot(got.getPayRun().getNotes(), got.getResult().getStatus());
        Destination[] chain = {
            new InvoiceBatchWorkflowDestination(channels),
            new RateLimitDestination(channels)
        };
        chain[1].deliver(row);
    }
}
