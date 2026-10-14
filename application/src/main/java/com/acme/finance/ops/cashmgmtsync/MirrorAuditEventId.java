package com.acme.finance.ops.cashmgmtsync;

import com.acme.assets.v1.DeleteDepreciationReportRequest;
import com.acme.assets.v1.DepreciationReportingServiceGrpc;
import com.acme.audit.v1.AuditEventServiceGrpc;
import com.acme.audit.v1.GetAuditEventRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.procurement.v1.EscalateGoodsReceiptRequest;
import com.acme.procurement.v1.GoodsReceiptApprovalServiceGrpc;

/** Reads acme.audit.v1.AuditEventService/GetAuditEvent and hands what it keeps to the handoff of its kind. */
final class MirrorAuditEventId {
    private MirrorAuditEventId() {}

    /** What the job keeps of each GetAuditEvent response. */
    record Snapshot(String correlationId, String kind) {}

    /** Where the job hands each snapshot. */
    interface Handoff {
        void send(Snapshot snapshot);
    }

    /** Passes snapshots to acme.procurement.v1.GoodsReceiptApprovalService. */
    static final class GoodsReceiptApprovalHandoff implements Handoff {
        private final GoodsReceiptApprovalServiceGrpc.GoodsReceiptApprovalServiceBlockingStub stub;

        GoodsReceiptApprovalHandoff(ChannelRegistry channels) {
            this.stub = GoodsReceiptApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.procurement.v1.GoodsReceiptApprovalService"));
        }

        @Override
        public void send(Snapshot snapshot) {
            stub.escalateGoodsReceipt(EscalateGoodsReceiptRequest.newBuilder()
                    .setGoodsReceiptId(snapshot.kind())
                    .build());
        }
    }

    /** Sends snapshots to acme.assets.v1.DepreciationReportingService. */
    static final class DepreciationReportingHandoff implements Handoff {
        private final DepreciationReportingServiceGrpc.DepreciationReportingServiceBlockingStub stub;

        DepreciationReportingHandoff(ChannelRegistry channels) {
            this.stub = DepreciationReportingServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.DepreciationReportingService"));
        }

        @Override
        public void send(Snapshot snapshot) {
            stub.deleteDepreciationReport(DeleteDepreciationReportRequest.newBuilder()
                    .setEtag(snapshot.correlationId())
                    .setReason(snapshot.kind())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = AuditEventServiceGrpc.newBlockingStub(channels.lookup("acme.audit.v1.AuditEventService"));
        var response = reader.getAuditEvent(GetAuditEventRequest.newBuilder().setAuditEventId("nightly-mirror-audit-event-id").build());
        Snapshot snapshot = new Snapshot(response.getResult().getCorrelationId(), response.getAuditEvent().getKind());
        deliverMirrorAuditEventId("depreciation-reporting", snapshot, channels);
    }

    /** Hands a snapshot to the handoff of its kind. */
    static void deliverMirrorAuditEventId(String kind, Snapshot snapshot, ChannelRegistry channels) {
        Handoff handoff = null;
        switch (kind) {
            case "goods-receipt-approval" -> handoff = new GoodsReceiptApprovalHandoff(channels);
            case "depreciation-reporting" -> handoff = new DepreciationReportingHandoff(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        }
        handoff.send(snapshot);
    }
}
