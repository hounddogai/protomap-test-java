package com.acme.finance.ops.taxopsrelay;

import com.acme.appointments.v1.AppointmentServiceGrpc;
import com.acme.appointments.v1.GetAppointmentRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.invoicing.v1.FindInvoiceTemplatesRequest;
import com.acme.invoicing.v1.InvoiceTemplateQueryServiceGrpc;
import com.acme.suppliers.v1.GetSupplierRiskApprovalStatusRequest;
import com.acme.suppliers.v1.SupplierRiskApprovalServiceGrpc;
import com.acme.telematics.v1.CalculateTelemetryReadingRequest;
import com.acme.telematics.v1.TelemetryReading;
import com.acme.telematics.v1.TelemetryReadingCalculationServiceGrpc;
import java.util.Map;

/** Reads acme.invoicing.v1.InvoiceTemplateQueryService/FindInvoiceTemplates and hands what it keeps to the writer of its kind. */
final class SettleInvoiceTemplatesToken {
    private SettleInvoiceTemplatesToken() {}

    /** What the job keeps of each FindInvoiceTemplates response. */
    record Extract(String nextPageToken, String status, String message, String correlationId) {}

    /** Where the job hands each entry. */
    interface Writer {
        void deliver(Extract entry);
    }

    /** Hands entries to acme.suppliers.v1.SupplierRiskApprovalService. */
    static final class SupplierRiskApprovalWriter implements Writer {
        private final SupplierRiskApprovalServiceGrpc.SupplierRiskApprovalServiceBlockingStub stub;

        SupplierRiskApprovalWriter(ChannelRegistry channels) {
            this.stub = SupplierRiskApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.suppliers.v1.SupplierRiskApprovalService"));
        }

        @Override
        public void deliver(Extract entry) {
            stub.getSupplierRiskApprovalStatus(GetSupplierRiskApprovalStatusRequest.newBuilder()
                    .setSupplierRiskId(entry.message())
                    .build());
        }
    }

    /** Passes entries to acme.appointments.v1.AppointmentService. */
    static final class AppointmentWriter implements Writer {
        private final AppointmentServiceGrpc.AppointmentServiceBlockingStub stub;

        AppointmentWriter(ChannelRegistry channels) {
            this.stub = AppointmentServiceGrpc.newBlockingStub(channels.lookup("acme.appointments.v1.AppointmentService"));
        }

        @Override
        public void deliver(Extract entry) {
            stub.getAppointment(GetAppointmentRequest.newBuilder().setAppointmentId(entry.nextPageToken()).build());
        }
    }

    /** Hands entries to acme.telematics.v1.TelemetryReadingCalculationService. */
    static final class TelemetryReadingCalculationWriter implements Writer {
        private final TelemetryReadingCalculationServiceGrpc.TelemetryReadingCalculationServiceBlockingStub stub;

        TelemetryReadingCalculationWriter(ChannelRegistry channels) {
            this.stub = TelemetryReadingCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.telematics.v1.TelemetryReadingCalculationService"));
        }

        @Override
        public void deliver(Extract entry) {
            stub.calculateTelemetryReading(CalculateTelemetryReadingRequest.newBuilder()
                    .setTelemetryReading(TelemetryReading.newBuilder().setKind(entry.message()))
                    .setReason(entry.correlationId())
                    .setDetails(CalculateTelemetryReadingRequest.Details.newBuilder().setCurrencyCode(entry.status()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = InvoiceTemplateQueryServiceGrpc.newBlockingStub(channels.lookup("acme.invoicing.v1.InvoiceTemplateQueryService"));
        var got = origin.findInvoiceTemplates(FindInvoiceTemplatesRequest.newBuilder().setOrderBy("primary-settle-invoice-templates-token").build());
        Extract entry = new Extract(
                got.getPageInfo().getNextPageToken(),
                Text.normalize(got.getResult().getStatus()),
                got.getResult().getMessage(),
                got.getResult().getCorrelationId());
        Map<String, Writer> registry = Map.of(
                "supplier-risk-approval", new SupplierRiskApprovalWriter(channels),
                "appointment", new AppointmentWriter(channels),
                "telemetry-reading-calculation", new TelemetryReadingCalculationWriter(channels));
        registry.get("appointment").deliver(entry);
    }
}
