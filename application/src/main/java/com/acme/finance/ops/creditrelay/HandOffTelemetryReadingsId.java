package com.acme.finance.ops.creditrelay;

import com.acme.finance.platform.ChannelRegistry;
import com.acme.insurance.v1.ApproveCoverageRequest;
import com.acme.insurance.v1.Coverage;
import com.acme.insurance.v1.CoverageApprovalServiceGrpc;
import com.acme.invoicing.v1.FindInvoiceTemplatesRequest;
import com.acme.invoicing.v1.InvoiceTemplateQueryServiceGrpc;
import com.acme.telematics.v1.ResolveTelemetryReadingsRequest;
import com.acme.telematics.v1.TelemetryReadingQueryServiceGrpc;
import java.util.Map;

/** Reads acme.telematics.v1.TelemetryReadingQueryService/ResolveTelemetryReadings and hands what it keeps to the writer of its kind. */
final class HandOffTelemetryReadingsId {
    private HandOffTelemetryReadingsId() {}

    /** What the job keeps of each ResolveTelemetryReadings response. */
    record Row(String correlationId, String status) {}

    /** Where the job hands each item. */
    interface Writer {
        void apply(Row item);
    }

    /** Writes items to acme.invoicing.v1.InvoiceTemplateQueryService. */
    static final class InvoiceTemplateQueryWriter implements Writer {
        private final InvoiceTemplateQueryServiceGrpc.InvoiceTemplateQueryServiceBlockingStub stub;

        InvoiceTemplateQueryWriter(ChannelRegistry channels) {
            this.stub = InvoiceTemplateQueryServiceGrpc.newBlockingStub(channels.lookup("acme.invoicing.v1.InvoiceTemplateQueryService"));
        }

        @Override
        public void apply(Row item) {
            stub.findInvoiceTemplates(FindInvoiceTemplatesRequest.newBuilder()
                    .setFilter(FindInvoiceTemplatesRequest.Filter.newBuilder().setOwnerId(item.correlationId()))
                    .setOrderBy(item.status())
                    .build());
        }
    }

    /** Hands items to acme.insurance.v1.CoverageApprovalService. */
    static final class CoverageApprovalWriter implements Writer {
        private final CoverageApprovalServiceGrpc.CoverageApprovalServiceBlockingStub stub;

        CoverageApprovalWriter(ChannelRegistry channels) {
            this.stub = CoverageApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.CoverageApprovalService"));
        }

        @Override
        public void apply(Row item) {
            stub.approveCoverage(ApproveCoverageRequest.newBuilder()
                    .setReason(item.correlationId())
                    .setCoverage(Coverage.newBuilder().setName(item.status()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = TelemetryReadingQueryServiceGrpc.newBlockingStub(channels.lookup("acme.telematics.v1.TelemetryReadingQueryService"));
        var reply = origin.resolveTelemetryReadings(ResolveTelemetryReadingsRequest.newBuilder().build());
        Row item = new Row(reply.getResult().getCorrelationId(), reply.getResult().getStatus());
        routeHandOffTelemetryReadingsId("coverage-approval", item, Map.of(
                "invoice-template-query", new InvoiceTemplateQueryWriter(channels),
                "coverage-approval", new CoverageApprovalWriter(channels)));
    }

    /** Hands an item to the writer registered for its kind. */
    static void routeHandOffTelemetryReadingsId(String kind, Row item, Map<String, Writer> registry) {
        Writer writer = registry.get(kind);
        if (writer == null) {
            throw new IllegalStateException("nothing registered for " + kind);
        }
        writer.apply(item);
    }
}
