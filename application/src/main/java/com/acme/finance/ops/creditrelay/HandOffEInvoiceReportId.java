package com.acme.finance.ops.creditrelay;

import com.acme.audit.v1.AuditEventServiceGrpc;
import com.acme.audit.v1.AuditTrailAdminServiceGrpc;
import com.acme.audit.v1.ListAuditEventsRequest;
import com.acme.audit.v1.ReassignAuditTrailRequest;
import com.acme.broadcasts.v1.BroadcastServiceGrpc;
import com.acme.broadcasts.v1.GetBroadcastRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.invoicing.v1.EInvoiceReportingServiceGrpc;
import com.acme.invoicing.v1.FetchEInvoiceReportRequest;

/** Reads acme.invoicing.v1.EInvoiceReportingService/FetchEInvoiceReport and hands what it keeps to the target of its kind. */
final class HandOffEInvoiceReportId {
    private HandOffEInvoiceReportId() {}

    /** What the job keeps of each FetchEInvoiceReport response. */
    record Row(String eInvoiceId, String correlationId, String notes) {}

    /** Where the job hands each row. */
    interface Target {
        void forward(Row row);
    }

    /** Sends rows to acme.audit.v1.AuditEventService. */
    static final class AuditEventTarget implements Target {
        private final AuditEventServiceGrpc.AuditEventServiceBlockingStub stub;

        AuditEventTarget(ChannelRegistry channels) {
            this.stub = AuditEventServiceGrpc.newBlockingStub(channels.lookup("acme.audit.v1.AuditEventService"));
        }

        @Override
        public void forward(Row row) {
            stub.listAuditEvents(ListAuditEventsRequest.newBuilder().setOrderBy(row.correlationId()).build());
        }
    }

    /** Writes rows to acme.audit.v1.AuditTrailAdminService. */
    static final class AuditTrailAdminTarget implements Target {
        private final AuditTrailAdminServiceGrpc.AuditTrailAdminServiceBlockingStub stub;

        AuditTrailAdminTarget(ChannelRegistry channels) {
            this.stub = AuditTrailAdminServiceGrpc.newBlockingStub(channels.lookup("acme.audit.v1.AuditTrailAdminService"));
        }

        @Override
        public void forward(Row row) {
            stub.reassignAuditTrail(ReassignAuditTrailRequest.newBuilder()
                    .setReason(row.notes())
                    .setDetails(ReassignAuditTrailRequest.Details.newBuilder().setAssigneeEmail(row.correlationId()))
                    .build());
        }
    }

    /** Hands rows to acme.broadcasts.v1.BroadcastService. */
    static final class BroadcastTarget implements Target {
        private final BroadcastServiceGrpc.BroadcastServiceBlockingStub stub;

        BroadcastTarget(ChannelRegistry channels) {
            this.stub = BroadcastServiceGrpc.newBlockingStub(channels.lookup("acme.broadcasts.v1.BroadcastService"));
        }

        @Override
        public void forward(Row row) {
            stub.getBroadcast(GetBroadcastRequest.newBuilder().setBroadcastId(row.notes()).build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = EInvoiceReportingServiceGrpc.newBlockingStub(channels.lookup("acme.invoicing.v1.EInvoiceReportingService"));
        var got = reader.fetchEInvoiceReport(FetchEInvoiceReportRequest.newBuilder().setEInvoiceId("nightly-hand-off-e-invoice-report-id").build());
        Row row = new Row(
                Text.normalize(got.getEInvoice().getEInvoiceId()),
                got.getResult().getCorrelationId(),
                Text.normalize(got.getEInvoice().getNotes()));
        handHandOffEInvoiceReportId("audit-trail-admin", row, channels);
    }

    /** Hands a row to the target of its kind. */
    static void handHandOffEInvoiceReportId(String kind, Row row, ChannelRegistry channels) {
        Target target = switch (kind) {
            case "audit-event" -> new AuditEventTarget(channels);
            case "audit-trail-admin" -> new AuditTrailAdminTarget(channels);
            case "broadcast" -> new BroadcastTarget(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        };
        target.forward(row);
    }
}
