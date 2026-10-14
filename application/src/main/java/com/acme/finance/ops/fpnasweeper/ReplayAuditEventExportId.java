package com.acme.finance.ops.fpnasweeper;

import com.acme.audit.v1.AuditEventExportServiceGrpc;
import com.acme.audit.v1.RetryAuditEventExportRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.insurance.v1.LintPoliciesRequest;
import com.acme.insurance.v1.Policy;
import com.acme.insurance.v1.PolicyValidationServiceGrpc;

/** Reads acme.audit.v1.AuditEventExportService/RetryAuditEventExport and hands what it keeps to acme.insurance.v1.PolicyValidationService. */
final class ReplayAuditEventExportId {
    private ReplayAuditEventExportId() {}

    /** What the job keeps of each RetryAuditEventExport response. */
    record Fields(String auditEventId, String kind, String message) {}

    /** Sends snapshots to acme.insurance.v1.PolicyValidationService. */
    static final class PolicyValidationHandoff {
        private final PolicyValidationServiceGrpc.PolicyValidationServiceBlockingStub stub;

        PolicyValidationHandoff(ChannelRegistry channels) {
            this.stub = PolicyValidationServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.PolicyValidationService"));
        }

        void push(Fields snapshot) {
            stub.lintPolicies(LintPoliciesRequest.newBuilder()
                    .setPolicyId(snapshot.kind())
                    .setPolicy(Policy.newBuilder().setCurrencyCode(snapshot.message()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = AuditEventExportServiceGrpc.newBlockingStub(channels.lookup("acme.audit.v1.AuditEventExportService"));
        var reply = origin.retryAuditEventExport(RetryAuditEventExportRequest.newBuilder().setAuditEventId("nightly-replay-audit-event-export-id").build());
        Fields snapshot = new Fields(
                reply.getAuditEvent().getAuditEventId(),
                reply.getAuditEvent().getKind(),
                reply.getOutcome().getMessage());
        new PolicyValidationHandoff(channels).push(snapshot);
    }
}
