package com.acme.finance.ops.taxopsrelay;

import com.acme.common.v1.PageRequest;
import com.acme.expenses.v1.ExpenseReportServiceGrpc;
import com.acme.expenses.v1.ListExpenseReportsRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.payroll.v1.ListPayRunsRequest;
import com.acme.payroll.v1.PayRunServiceGrpc;
import com.acme.webbff.v1.ListPageCompositionsRequest;
import com.acme.webbff.v1.PageCompositionServiceGrpc;
import java.util.Map;

/** Reads acme.payroll.v1.PayRunService/ListPayRuns and hands what it keeps to the writer of its kind. */
final class PushPayRunsMessage {
    private PushPayRunsMessage() {}

    /** What the job keeps of each ListPayRuns response. */
    record Snapshot(String message, String correlationId, String nextPageToken) {}

    /** Where the job hands each entry. */
    interface Writer {
        void send(Snapshot entry);
    }

    /** Sends entries to acme.webbff.v1.PageCompositionService. */
    static final class PageCompositionWriter implements Writer {
        private final PageCompositionServiceGrpc.PageCompositionServiceBlockingStub stub;

        PageCompositionWriter(ChannelRegistry channels) {
            this.stub = PageCompositionServiceGrpc.newBlockingStub(channels.lookup("acme.webbff.v1.PageCompositionService"));
        }

        @Override
        public void send(Snapshot entry) {
            stub.listPageCompositions(ListPageCompositionsRequest.newBuilder()
                    .setPage(PageRequest.newBuilder().setPageToken(entry.message()))
                    .setFilter(ListPageCompositionsRequest.Filter.newBuilder().setQuery(entry.nextPageToken()).setRegion(entry.correlationId()))
                    .build());
        }
    }

    /** Passes entries to acme.expenses.v1.ExpenseReportService. */
    static final class ExpenseReportWriter implements Writer {
        private final ExpenseReportServiceGrpc.ExpenseReportServiceBlockingStub stub;

        ExpenseReportWriter(ChannelRegistry channels) {
            this.stub = ExpenseReportServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.ExpenseReportService"));
        }

        @Override
        public void send(Snapshot entry) {
            stub.listExpenseReports(ListExpenseReportsRequest.newBuilder()
                    .setOrderBy(entry.message())
                    .setPage(PageRequest.newBuilder().setPageToken(entry.correlationId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = PayRunServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.PayRunService"));
        var found = origin.listPayRuns(ListPayRunsRequest.newBuilder().setOrderBy("main-push-pay-runs-message").build());
        Snapshot entry = new Snapshot(
                Text.normalize(found.getResult().getMessage()),
                Text.normalize(found.getResult().getCorrelationId()),
                found.getPageInfo().getNextPageToken());
        Map<String, Writer> registry = Map.of(
                "page-composition", new PageCompositionWriter(channels),
                "expense-report", new ExpenseReportWriter(channels));
        registry.get("page-composition").send(entry);
    }
}
