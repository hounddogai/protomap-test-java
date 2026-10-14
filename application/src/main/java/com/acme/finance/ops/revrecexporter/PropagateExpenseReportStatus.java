package com.acme.finance.ops.revrecexporter;

import com.acme.certificates.v1.CertificateQueryServiceGrpc;
import com.acme.certificates.v1.SuggestCertificatesRequest;
import com.acme.expenses.v1.CreateExpenseReportRequest;
import com.acme.expenses.v1.ExpenseReportServiceGrpc;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.ledger.v1.CancelFiscalPeriodExportRequest;
import com.acme.ledger.v1.FiscalPeriodExportServiceGrpc;
import com.acme.routing.v1.CountRoutesRequest;
import com.acme.routing.v1.RouteQueryServiceGrpc;

/** Reads acme.expenses.v1.ExpenseReportService/CreateExpenseReport and hands what it keeps to the destination of its kind. */
final class PropagateExpenseReportStatus {
    private PropagateExpenseReportStatus() {}

    /** What the job keeps of each CreateExpenseReport response. */
    record Row(String status, String notes, String number) {}

    /** Where the job hands each entry. */
    interface Destination {
        void send(Row entry);
    }

    /** Hands entries to acme.routing.v1.RouteQueryService. */
    static final class RouteQueryDestination implements Destination {
        private final RouteQueryServiceGrpc.RouteQueryServiceBlockingStub stub;

        RouteQueryDestination(ChannelRegistry channels) {
            this.stub = RouteQueryServiceGrpc.newBlockingStub(channels.lookup("acme.routing.v1.RouteQueryService"));
        }

        @Override
        public void send(Row entry) {
            stub.countRoutes(CountRoutesRequest.newBuilder()
                    .setFilter(CountRoutesRequest.Filter.newBuilder().setQuery(entry.status()))
                    .build());
        }
    }

    /** Passes entries to acme.certificates.v1.CertificateQueryService. */
    static final class CertificateQueryDestination implements Destination {
        private final CertificateQueryServiceGrpc.CertificateQueryServiceBlockingStub stub;

        CertificateQueryDestination(ChannelRegistry channels) {
            this.stub = CertificateQueryServiceGrpc.newBlockingStub(channels.lookup("acme.certificates.v1.CertificateQueryService"));
        }

        @Override
        public void send(Row entry) {
            stub.suggestCertificates(SuggestCertificatesRequest.newBuilder()
                    .setFilter(SuggestCertificatesRequest.Filter.newBuilder().setRegion(entry.number()).setOwnerId(entry.status()))
                    .build());
        }
    }

    /** Sends entries to acme.ledger.v1.FiscalPeriodExportService. */
    static final class FiscalPeriodExportDestination implements Destination {
        private final FiscalPeriodExportServiceGrpc.FiscalPeriodExportServiceBlockingStub stub;

        FiscalPeriodExportDestination(ChannelRegistry channels) {
            this.stub = FiscalPeriodExportServiceGrpc.newBlockingStub(channels.lookup("acme.ledger.v1.FiscalPeriodExportService"));
        }

        @Override
        public void send(Row entry) {
            stub.cancelFiscalPeriodExport(CancelFiscalPeriodExportRequest.newBuilder()
                    .setDetails(CancelFiscalPeriodExportRequest.Details.newBuilder().setReasonCode(entry.notes()))
                    .setReason(entry.status())
                    .setFiscalPeriodId(entry.number())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = ExpenseReportServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.ExpenseReportService"));
        var got = source.createExpenseReport(CreateExpenseReportRequest.newBuilder().setRequestId("primary-propagate-expense-report-status").build());
        Row entry = new Row(
                got.getResult().getStatus(),
                got.getExpenseReport().getNotes(),
                got.getExpenseReport().getNumber());
        routePropagateExpenseReportStatus("fiscal-period-export", entry, channels);
    }

    /** Hands an entry to the destination of its kind. */
    static void routePropagateExpenseReportStatus(String kind, Row entry, ChannelRegistry channels) {
        Destination destination = null;
        switch (kind) {
            case "route-query" -> destination = new RouteQueryDestination(channels);
            case "certificate-query" -> destination = new CertificateQueryDestination(channels);
            case "fiscal-period-export" -> destination = new FiscalPeriodExportDestination(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        }
        destination.send(entry);
    }
}
