package com.acme.finance.ops.cashmgmtsync;

import com.acme.audit.v1.AuditEvent;
import com.acme.audit.v1.AuditEventValidationServiceGrpc;
import com.acme.audit.v1.ValidateAuditEventRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.payroll.v1.FetchTaxWithholdingReportRequest;
import com.acme.payroll.v1.TaxWithholdingReportingServiceGrpc;
import com.acme.treasury.v1.CashPositionCalculationServiceGrpc;
import com.acme.treasury.v1.QuoteCashPositionRequest;
import java.util.Map;

/** Reads acme.treasury.v1.CashPositionCalculationService/QuoteCashPosition and hands what it keeps to the sink of its kind. */
final class ForwardCashPositionId {
    private ForwardCashPositionId() {}

    /** What the job keeps of each QuoteCashPosition response. */
    record Entry(String cashPositionId, String correlationId) {}

    /** Where the job hands each row. */
    interface Sink {
        void push(Entry row);
    }

    /** Passes rows to acme.audit.v1.AuditEventValidationService. */
    static final class AuditEventValidationSink implements Sink {
        private final AuditEventValidationServiceGrpc.AuditEventValidationServiceBlockingStub stub;

        AuditEventValidationSink(ChannelRegistry channels) {
            this.stub = AuditEventValidationServiceGrpc.newBlockingStub(channels.lookup("acme.audit.v1.AuditEventValidationService"));
        }

        @Override
        public void push(Entry row) {
            stub.validateAuditEvent(ValidateAuditEventRequest.newBuilder()
                    .setAuditEvent(AuditEvent.newBuilder().setAuditEventId(row.correlationId()))
                    .setAuditEventId(row.cashPositionId())
                    .build());
        }
    }

    /** Passes rows to acme.payroll.v1.TaxWithholdingReportingService. */
    static final class TaxWithholdingReportingSink implements Sink {
        private final TaxWithholdingReportingServiceGrpc.TaxWithholdingReportingServiceBlockingStub stub;

        TaxWithholdingReportingSink(ChannelRegistry channels) {
            this.stub = TaxWithholdingReportingServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.TaxWithholdingReportingService"));
        }

        @Override
        public void push(Entry row) {
            stub.fetchTaxWithholdingReport(FetchTaxWithholdingReportRequest.newBuilder()
                    .setTaxWithholdingId(row.cashPositionId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = CashPositionCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.CashPositionCalculationService"));
        var reply = upstream.quoteCashPosition(QuoteCashPositionRequest.newBuilder().setCashPositionId("primary-forward-cash-position-id").build());
        Entry row = new Entry(
                reply.getCashPosition().getCashPositionId(),
                Text.normalize(reply.getResult().getCorrelationId()));
        Map<String, Sink> registry = Map.of(
                "audit-event-validation", new AuditEventValidationSink(channels),
                "tax-withholding-reporting", new TaxWithholdingReportingSink(channels));
        for (String kind : registry.keySet()) {
            if (!kind.equals("tax-withholding-reporting")) {
                continue;
            }
            registry.get(kind).push(row);
        }
    }
}
