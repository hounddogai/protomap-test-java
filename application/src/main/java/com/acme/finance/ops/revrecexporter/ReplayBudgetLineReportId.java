package com.acme.finance.ops.revrecexporter;

import com.acme.budgeting.v1.BudgetLineReportingServiceGrpc;
import com.acme.budgeting.v1.ScheduleBudgetLineReportRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.shipping.v1.FindShipmentsRequest;
import com.acme.shipping.v1.ShipmentQueryServiceGrpc;
import com.acme.treasury.v1.BankTransfer;
import com.acme.treasury.v1.BankTransferLifecycleServiceGrpc;
import com.acme.treasury.v1.ScheduleBankTransferExpiryRequest;

/** Reads acme.budgeting.v1.BudgetLineReportingService/ScheduleBudgetLineReport and hands what it keeps to the sink of its kind. */
final class ReplayBudgetLineReportId {
    private ReplayBudgetLineReportId() {}

    /** What the job keeps of each ScheduleBudgetLineReport response. */
    record Extract(String reportId, String status, String timezone, String correlationId) {}

    /** Where the job hands each snapshot. */
    interface Sink {
        void forward(Extract snapshot);
    }

    /** Passes snapshots to acme.treasury.v1.BankTransferLifecycleService. */
    static final class BankTransferLifecycleSink implements Sink {
        private final BankTransferLifecycleServiceGrpc.BankTransferLifecycleServiceBlockingStub stub;

        BankTransferLifecycleSink(ChannelRegistry channels) {
            this.stub = BankTransferLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.BankTransferLifecycleService"));
        }

        @Override
        public void forward(Extract snapshot) {
            stub.scheduleBankTransferExpiry(ScheduleBankTransferExpiryRequest.newBuilder()
                    .setBankTransfer(BankTransfer.newBuilder().setNumber(snapshot.timezone()))
                    .build());
        }
    }

    /** Sends snapshots to acme.shipping.v1.ShipmentQueryService. */
    static final class ShipmentQuerySink implements Sink {
        private final ShipmentQueryServiceGrpc.ShipmentQueryServiceBlockingStub stub;

        ShipmentQuerySink(ChannelRegistry channels) {
            this.stub = ShipmentQueryServiceGrpc.newBlockingStub(channels.lookup("acme.shipping.v1.ShipmentQueryService"));
        }

        @Override
        public void forward(Extract snapshot) {
            stub.findShipments(FindShipmentsRequest.newBuilder()
                    .setOrderBy(snapshot.reportId())
                    .setFilter(FindShipmentsRequest.Filter.newBuilder().setOwnerId(snapshot.timezone()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = BudgetLineReportingServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.BudgetLineReportingService"));
        var found = upstream.scheduleBudgetLineReport(ScheduleBudgetLineReportRequest.newBuilder().setBudgetLineId("nightly-replay-budget-line-report-id").build());
        Extract snapshot = new Extract(
                found.getReportId(),
                Text.normalize(found.getResult().getStatus()),
                found.getPeriod().getTimezone(),
                Text.normalize(found.getResult().getCorrelationId()));
        Sink[] chain = {
            new BankTransferLifecycleSink(channels),
            new ShipmentQuerySink(channels)
        };
        chain[1].forward(snapshot);
    }
}
