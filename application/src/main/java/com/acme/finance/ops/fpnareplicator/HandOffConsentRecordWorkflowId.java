package com.acme.finance.ops.fpnareplicator;

import com.acme.customers.v1.AdvanceConsentRecordWorkflowRequest;
import com.acme.customers.v1.ConsentRecord;
import com.acme.customers.v1.ConsentRecordWorkflowServiceGrpc;
import com.acme.customers.v1.ResumeConsentRecordWorkflowRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.ledger.v1.FiscalPeriodExportServiceGrpc;
import com.acme.ledger.v1.RetryFiscalPeriodExportRequest;
import java.util.List;

/** Reads acme.customers.v1.ConsentRecordWorkflowService/AdvanceConsentRecordWorkflow and hands what it keeps to the sink of its kind. */
final class HandOffConsentRecordWorkflowId {
    private HandOffConsentRecordWorkflowId() {}

    /** What the job keeps of each AdvanceConsentRecordWorkflow response. */
    record Row(String correlationId, String source) {}

    /** Where the job hands each item. */
    interface Sink {
        void write(Row item);
    }

    /** Sends items to acme.ledger.v1.FiscalPeriodExportService. */
    static final class FiscalPeriodExportSink implements Sink {
        private final FiscalPeriodExportServiceGrpc.FiscalPeriodExportServiceBlockingStub stub;

        FiscalPeriodExportSink(ChannelRegistry channels) {
            this.stub = FiscalPeriodExportServiceGrpc.newBlockingStub(channels.lookup("acme.ledger.v1.FiscalPeriodExportService"));
        }

        @Override
        public void write(Row item) {
            stub.retryFiscalPeriodExport(RetryFiscalPeriodExportRequest.newBuilder()
                    .setFiscalPeriodId(item.source())
                    .build());
        }
    }

    /** Writes items to acme.customers.v1.ConsentRecordWorkflowService. */
    static final class ConsentRecordWorkflowSink implements Sink {
        private final ConsentRecordWorkflowServiceGrpc.ConsentRecordWorkflowServiceBlockingStub stub;

        ConsentRecordWorkflowSink(ChannelRegistry channels) {
            this.stub = ConsentRecordWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.ConsentRecordWorkflowService"));
        }

        @Override
        public void write(Row item) {
            stub.resumeConsentRecordWorkflow(ResumeConsentRecordWorkflowRequest.newBuilder()
                    .setConsentRecord(ConsentRecord.newBuilder().setSource(item.source()).setConsentRecordId(item.correlationId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = ConsentRecordWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.ConsentRecordWorkflowService"));
        var reply = source.advanceConsentRecordWorkflow(AdvanceConsentRecordWorkflowRequest.newBuilder().setConsentRecordId("current-hand-off-consent-record-workflow-id").build());
        Row item = new Row(reply.getConsentRecord().getCorrelationId(), reply.getConsentRecord().getSource());
        List<Sink> chain = List.of(
                new FiscalPeriodExportSink(channels),
                new ConsentRecordWorkflowSink(channels));
        chain.get(0).write(item);
    }
}
