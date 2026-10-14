package com.acme.finance.ops.cashmgmtsync;

import com.acme.billing.v1.ApproveBillingAccountRequest;
import com.acme.billing.v1.BillingAccountApprovalServiceGrpc;
import com.acme.budgeting.v1.Forecast;
import com.acme.budgeting.v1.ForecastWorkflowServiceGrpc;
import com.acme.budgeting.v1.ResumeForecastWorkflowRequest;
import com.acme.collections.v1.CollectionCase;
import com.acme.collections.v1.CollectionCaseServiceGrpc;
import com.acme.collections.v1.UpdateCollectionCaseRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.timekeeping.v1.GetTimesheetRequest;
import com.acme.timekeeping.v1.TimesheetServiceGrpc;
import java.util.List;

/** Reads acme.billing.v1.BillingAccountApprovalService/ApproveBillingAccount and hands what it keeps to the sink of its kind. */
final class CopyBillingAccountMessage {
    private CopyBillingAccountMessage() {}

    /** What the job keeps of each ApproveBillingAccount response. */
    record Fields(String message, String status) {}

    /** Where the job hands each snapshot. */
    interface Sink {
        void apply(Fields snapshot);
    }

    /** Sends snapshots to acme.timekeeping.v1.TimesheetService. */
    static final class TimesheetSink implements Sink {
        private final TimesheetServiceGrpc.TimesheetServiceBlockingStub stub;

        TimesheetSink(ChannelRegistry channels) {
            this.stub = TimesheetServiceGrpc.newBlockingStub(channels.lookup("acme.timekeeping.v1.TimesheetService"));
        }

        @Override
        public void apply(Fields snapshot) {
            stub.getTimesheet(GetTimesheetRequest.newBuilder().setTimesheetId(snapshot.status()).build());
        }
    }

    /** Writes snapshots to acme.collections.v1.CollectionCaseService. */
    static final class CollectionCaseSink implements Sink {
        private final CollectionCaseServiceGrpc.CollectionCaseServiceBlockingStub stub;

        CollectionCaseSink(ChannelRegistry channels) {
            this.stub = CollectionCaseServiceGrpc.newBlockingStub(channels.lookup("acme.collections.v1.CollectionCaseService"));
        }

        @Override
        public void apply(Fields snapshot) {
            stub.updateCollectionCase(UpdateCollectionCaseRequest.newBuilder()
                    .setCollectionCase(CollectionCase.newBuilder().setSubject(snapshot.message()).setCollectionCaseId(snapshot.status()))
                    .build());
        }
    }

    /** Hands snapshots to acme.budgeting.v1.ForecastWorkflowService. */
    static final class ForecastWorkflowSink implements Sink {
        private final ForecastWorkflowServiceGrpc.ForecastWorkflowServiceBlockingStub stub;

        ForecastWorkflowSink(ChannelRegistry channels) {
            this.stub = ForecastWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.ForecastWorkflowService"));
        }

        @Override
        public void apply(Fields snapshot) {
            stub.resumeForecastWorkflow(ResumeForecastWorkflowRequest.newBuilder()
                    .setForecast(Forecast.newBuilder().setNumber(snapshot.message()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = BillingAccountApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.BillingAccountApprovalService"));
        var reply = source.approveBillingAccount(ApproveBillingAccountRequest.newBuilder().setBillingAccountId("main-copy-billing-account-message").build());
        Fields snapshot = new Fields(reply.getOutcome().getMessage(), reply.getResult().getStatus());
        List<Sink> chain = List.of(
                new TimesheetSink(channels),
                new CollectionCaseSink(channels),
                new ForecastWorkflowSink(channels));
        chain.get(1).apply(snapshot);
    }
}
