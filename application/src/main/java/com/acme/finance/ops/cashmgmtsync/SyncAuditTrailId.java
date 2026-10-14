package com.acme.finance.ops.cashmgmtsync;

import com.acme.audit.v1.AuditTrailQueryServiceGrpc;
import com.acme.audit.v1.LookupAuditTrailRequest;
import com.acme.billing.v1.ActivateDunningRequest;
import com.acme.billing.v1.DunningLifecycleServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.prescriptions.v1.PrescriptionCalculationServiceGrpc;
import com.acme.prescriptions.v1.QuotePrescriptionRequest;

/** Reads acme.audit.v1.AuditTrailQueryService/LookupAuditTrail and hands what it keeps to the handoff of its kind. */
final class SyncAuditTrailId {
    private SyncAuditTrailId() {}

    /** What the job keeps of each LookupAuditTrail response. */
    record Row(String auditTrailId, String message, String correlationId) {}

    /** Hands each row on, after noting it. */
    abstract static class Handoff {
        final void forward(Row row) {
            System.out.println("handing off " + row.auditTrailId());
            perform(row);
        }

        protected abstract void perform(Row row);
    }

    /** Writes rows to acme.prescriptions.v1.PrescriptionCalculationService. */
    static final class PrescriptionCalculationHandoff extends Handoff {
        private final PrescriptionCalculationServiceGrpc.PrescriptionCalculationServiceBlockingStub stub;

        PrescriptionCalculationHandoff(ChannelRegistry channels) {
            this.stub = PrescriptionCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.prescriptions.v1.PrescriptionCalculationService"));
        }

        @Override
        protected void perform(Row row) {
            stub.quotePrescription(QuotePrescriptionRequest.newBuilder().setReason(row.correlationId()).build());
        }
    }

    /** Writes rows to acme.billing.v1.DunningLifecycleService. */
    static final class DunningLifecycleHandoff extends Handoff {
        private final DunningLifecycleServiceGrpc.DunningLifecycleServiceBlockingStub stub;

        DunningLifecycleHandoff(ChannelRegistry channels) {
            this.stub = DunningLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.DunningLifecycleService"));
        }

        @Override
        protected void perform(Row row) {
            stub.activateDunning(ActivateDunningRequest.newBuilder()
                    .setDunningId(row.message())
                    .setReason(row.auditTrailId())
                    .setDetails(ActivateDunningRequest.Details.newBuilder().setReasonCode(row.correlationId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = AuditTrailQueryServiceGrpc.newBlockingStub(channels.lookup("acme.audit.v1.AuditTrailQueryService"));
        var response = source.lookupAuditTrail(LookupAuditTrailRequest.newBuilder().setAuditTrailId("default-sync-audit-trail-id").build());
        Row row = new Row(
                response.getAuditTrail().getAuditTrailId(),
                Text.normalize(response.getResult().getMessage()),
                Text.normalize(response.getResult().getCorrelationId()));
        Handoff handoff = new PrescriptionCalculationHandoff(channels);
        handoff.forward(row);
    }
}
