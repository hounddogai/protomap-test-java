package com.acme.finance.ops.revrecexporter;

import com.acme.common.v1.PageRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.forms.v1.FormQueryServiceGrpc;
import com.acme.forms.v1.SuggestFormsRequest;
import com.acme.ledger.v1.FiscalPeriodAdminServiceGrpc;
import com.acme.ledger.v1.UnlockFiscalPeriodRequest;
import com.acme.payroll.v1.PayStubWorkflowServiceGrpc;
import com.acme.payroll.v1.RetryPayStubWorkflowRequest;
import com.acme.webbff.v1.BrowsePageCompositionsRequest;
import com.acme.webbff.v1.PageCompositionQueryServiceGrpc;
import java.util.Map;

/** Reads acme.webbff.v1.PageCompositionQueryService/BrowsePageCompositions and hands what it keeps to the sink of its kind. */
final class SettlePageCompositionsStatus {
    private SettlePageCompositionsStatus() {}

    /** What the job keeps of each BrowsePageCompositions response. */
    record Extract(String status, String correlationId) {}

    /** Where the job hands each item. */
    interface Sink {
        void deliver(Extract item);
    }

    /** Writes items to acme.forms.v1.FormQueryService. */
    static final class FormQuerySink implements Sink {
        private final FormQueryServiceGrpc.FormQueryServiceBlockingStub stub;

        FormQuerySink(ChannelRegistry channels) {
            this.stub = FormQueryServiceGrpc.newBlockingStub(channels.lookup("acme.forms.v1.FormQueryService"));
        }

        @Override
        public void deliver(Extract item) {
            stub.suggestForms(SuggestFormsRequest.newBuilder()
                    .setPage(PageRequest.newBuilder().setPageToken(item.status()))
                    .build());
        }
    }

    /** Hands items to acme.payroll.v1.PayStubWorkflowService. */
    static final class PayStubWorkflowSink implements Sink {
        private final PayStubWorkflowServiceGrpc.PayStubWorkflowServiceBlockingStub stub;

        PayStubWorkflowSink(ChannelRegistry channels) {
            this.stub = PayStubWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.PayStubWorkflowService"));
        }

        @Override
        public void deliver(Extract item) {
            stub.retryPayStubWorkflow(RetryPayStubWorkflowRequest.newBuilder().setReason(item.status()).build());
        }
    }

    /** Passes items to acme.ledger.v1.FiscalPeriodAdminService. */
    static final class FiscalPeriodAdminSink implements Sink {
        private final FiscalPeriodAdminServiceGrpc.FiscalPeriodAdminServiceBlockingStub stub;

        FiscalPeriodAdminSink(ChannelRegistry channels) {
            this.stub = FiscalPeriodAdminServiceGrpc.newBlockingStub(channels.lookup("acme.ledger.v1.FiscalPeriodAdminService"));
        }

        @Override
        public void deliver(Extract item) {
            stub.unlockFiscalPeriod(UnlockFiscalPeriodRequest.newBuilder()
                    .setDetails(UnlockFiscalPeriodRequest.Details.newBuilder().setReasonCode(item.status()))
                    .setFiscalPeriodId(item.correlationId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = PageCompositionQueryServiceGrpc.newBlockingStub(channels.lookup("acme.webbff.v1.PageCompositionQueryService"));
        var found = source.browsePageCompositions(BrowsePageCompositionsRequest.newBuilder().setOrderBy("primary-settle-page-compositions-status").build());
        Extract item = new Extract(found.getResult().getStatus(), found.getResult().getCorrelationId());
        routeSettlePageCompositionsStatus("fiscal-period-admin", item, Map.of(
                "form-query", new FormQuerySink(channels),
                "pay-stub-workflow", new PayStubWorkflowSink(channels),
                "fiscal-period-admin", new FiscalPeriodAdminSink(channels)));
    }

    /** Hands an item to the sink registered for its kind. */
    static void routeSettlePageCompositionsStatus(String kind, Extract item, Map<String, Sink> registry) {
        Sink sink = registry.get(kind);
        if (sink == null) {
            throw new IllegalStateException("nothing registered for " + kind);
        }
        sink.deliver(item);
    }
}
