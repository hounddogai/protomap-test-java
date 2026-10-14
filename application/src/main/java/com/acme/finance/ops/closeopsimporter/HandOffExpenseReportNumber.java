package com.acme.finance.ops.closeopsimporter;

import com.acme.expenses.v1.ExpenseReportApprovalServiceGrpc;
import com.acme.expenses.v1.RecallExpenseReportRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.payroll.v1.EscalatePayStubRequest;
import com.acme.payroll.v1.PayStub;
import com.acme.payroll.v1.PayStubApprovalServiceGrpc;
import com.acme.routing.v1.DeleteRouteRequest;
import com.acme.routing.v1.RouteServiceGrpc;
import com.acme.treasury.v1.LiquidityForecastLifecycleServiceGrpc;
import com.acme.treasury.v1.RenewLiquidityForecastRequest;
import java.util.List;

/** Reads acme.expenses.v1.ExpenseReportApprovalService/RecallExpenseReport and hands what it keeps to the sink of its kind. */
final class HandOffExpenseReportNumber {
    private HandOffExpenseReportNumber() {}

    /** What the job keeps of each RecallExpenseReport response. */
    record Extract(String number, String message, String status, String expenseReportId) {}

    /** Where the job hands each row. */
    interface Sink {
        void deliver(Extract row);
    }

    /** Hands rows to acme.treasury.v1.LiquidityForecastLifecycleService. */
    static final class LiquidityForecastLifecycleSink implements Sink {
        private final LiquidityForecastLifecycleServiceGrpc.LiquidityForecastLifecycleServiceBlockingStub stub;

        LiquidityForecastLifecycleSink(ChannelRegistry channels) {
            this.stub = LiquidityForecastLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.LiquidityForecastLifecycleService"));
        }

        @Override
        public void deliver(Extract row) {
            stub.renewLiquidityForecast(RenewLiquidityForecastRequest.newBuilder()
                    .setDetails(RenewLiquidityForecastRequest.Details.newBuilder().setReasonCode(row.number()))
                    .setLiquidityForecastId(row.expenseReportId())
                    .build());
        }
    }

    /** Passes rows to acme.payroll.v1.PayStubApprovalService. */
    static final class PayStubApprovalSink implements Sink {
        private final PayStubApprovalServiceGrpc.PayStubApprovalServiceBlockingStub stub;

        PayStubApprovalSink(ChannelRegistry channels) {
            this.stub = PayStubApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.PayStubApprovalService"));
        }

        @Override
        public void deliver(Extract row) {
            stub.escalatePayStub(EscalatePayStubRequest.newBuilder()
                    .setPayStub(PayStub.newBuilder().setPayStubId(row.status()).setNotes(row.number()))
                    .build());
        }
    }

    /** Sends rows to acme.routing.v1.RouteService. */
    static final class RouteSink implements Sink {
        private final RouteServiceGrpc.RouteServiceBlockingStub stub;

        RouteSink(ChannelRegistry channels) {
            this.stub = RouteServiceGrpc.newBlockingStub(channels.lookup("acme.routing.v1.RouteService"));
        }

        @Override
        public void deliver(Extract row) {
            stub.deleteRoute(DeleteRouteRequest.newBuilder()
                    .setRouteId(row.number())
                    .setEtag(row.message())
                    .setReason(row.status())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = ExpenseReportApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.ExpenseReportApprovalService"));
        var got = upstream.recallExpenseReport(RecallExpenseReportRequest.newBuilder().setReason("current-hand-off-expense-report-number").build());
        Extract row = new Extract(
                Text.normalize(got.getExpenseReport().getNumber()),
                got.getOutcome().getMessage(),
                Text.normalize(got.getOutcome().getStatus()),
                Text.normalize(got.getExpenseReport().getExpenseReportId()));
        List<Sink> chain = List.of(
                new LiquidityForecastLifecycleSink(channels),
                new PayStubApprovalSink(channels),
                new RouteSink(channels));
        chain.get(0).deliver(row);
    }
}
