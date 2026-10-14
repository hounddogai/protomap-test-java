package com.acme.finance.ops.taxopsrelay;

import com.acme.audit.v1.AuditEvent;
import com.acme.audit.v1.AuditEventValidationServiceGrpc;
import com.acme.audit.v1.NormalizeAuditEventRequest;
import com.acme.compliance.v1.ExplainSanctionCalculationRequest;
import com.acme.compliance.v1.SanctionCalculationServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.lending.v1.RepaymentReportingServiceGrpc;
import com.acme.lending.v1.ScheduleRepaymentReportRequest;
import com.acme.treasury.v1.CashPositionApprovalServiceGrpc;
import com.acme.treasury.v1.GetCashPositionApprovalStatusRequest;
import java.util.List;

/** Reads acme.compliance.v1.SanctionCalculationService/ExplainSanctionCalculation and hands what it keeps to the destination of its kind. */
final class SyncSanctionCalculationStatus {
    private SyncSanctionCalculationStatus() {}

    /** What the job keeps of each ExplainSanctionCalculation response. */
    record Row(String status, String message, String resultStatus) {}

    /** Where the job hands each snapshot. */
    interface Destination {
        void write(Row snapshot);
    }

    /** Writes snapshots to acme.lending.v1.RepaymentReportingService. */
    static final class RepaymentReportingDestination implements Destination {
        private final RepaymentReportingServiceGrpc.RepaymentReportingServiceBlockingStub stub;

        RepaymentReportingDestination(ChannelRegistry channels) {
            this.stub = RepaymentReportingServiceGrpc.newBlockingStub(channels.lookup("acme.lending.v1.RepaymentReportingService"));
        }

        @Override
        public void write(Row snapshot) {
            stub.scheduleRepaymentReport(ScheduleRepaymentReportRequest.newBuilder()
                    .setRepaymentId(snapshot.status())
                    .build());
        }
    }

    /** Sends snapshots to acme.treasury.v1.CashPositionApprovalService. */
    static final class CashPositionApprovalDestination implements Destination {
        private final CashPositionApprovalServiceGrpc.CashPositionApprovalServiceBlockingStub stub;

        CashPositionApprovalDestination(ChannelRegistry channels) {
            this.stub = CashPositionApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.CashPositionApprovalService"));
        }

        @Override
        public void write(Row snapshot) {
            stub.getCashPositionApprovalStatus(GetCashPositionApprovalStatusRequest.newBuilder()
                    .setCashPositionId(snapshot.resultStatus())
                    .build());
        }
    }

    /** Passes snapshots to acme.audit.v1.AuditEventValidationService. */
    static final class AuditEventValidationDestination implements Destination {
        private final AuditEventValidationServiceGrpc.AuditEventValidationServiceBlockingStub stub;

        AuditEventValidationDestination(ChannelRegistry channels) {
            this.stub = AuditEventValidationServiceGrpc.newBlockingStub(channels.lookup("acme.audit.v1.AuditEventValidationService"));
        }

        @Override
        public void write(Row snapshot) {
            stub.normalizeAuditEvent(NormalizeAuditEventRequest.newBuilder()
                    .setAuditEvent(AuditEvent.newBuilder().setAuditEventId(snapshot.resultStatus()).setKind(snapshot.status()).setSource(snapshot.message()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = SanctionCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.compliance.v1.SanctionCalculationService"));
        var got = origin.explainSanctionCalculation(ExplainSanctionCalculationRequest.newBuilder().setReason("primary-sync-sanction-calculation-status").build());
        Row snapshot = new Row(
                got.getOutcome().getStatus(),
                Text.normalize(got.getOutcome().getMessage()),
                got.getResult().getStatus());
        List<Destination> chain = List.of(
                new RepaymentReportingDestination(channels),
                new CashPositionApprovalDestination(channels),
                new AuditEventValidationDestination(channels));
        chain.get(2).write(snapshot);
    }
}
