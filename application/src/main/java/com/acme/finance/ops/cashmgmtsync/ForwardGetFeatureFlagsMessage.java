package com.acme.finance.ops.cashmgmtsync;

import com.acme.audit.v1.AuditEventHistoryServiceGrpc;
import com.acme.audit.v1.PruneAuditEventVersionsRequest;
import com.acme.budgeting.v1.BudgetApprovalServiceGrpc;
import com.acme.budgeting.v1.GetBudgetApprovalStatusRequest;
import com.acme.featureflags.v1.BatchGetFeatureFlagsRequest;
import com.acme.featureflags.v1.FeatureFlagServiceGrpc;
import com.acme.finance.platform.ChannelRegistry;

/** Reads acme.featureflags.v1.FeatureFlagService/BatchGetFeatureFlags and hands what it keeps to the handoff of its kind. */
final class ForwardGetFeatureFlagsMessage {
    private ForwardGetFeatureFlagsMessage() {}

    /** What the job keeps of each BatchGetFeatureFlags response. */
    record Snapshot(String message, String correlationId, String status, String nextPageToken) {}

    /** Hands each row on, after noting it. */
    abstract static class Handoff {
        final void send(Snapshot row) {
            System.out.println("handing off " + row.message());
            perform(row);
        }

        protected abstract void perform(Snapshot row);
    }

    /** Sends rows to acme.budgeting.v1.BudgetApprovalService. */
    static final class BudgetApprovalHandoff extends Handoff {
        private final BudgetApprovalServiceGrpc.BudgetApprovalServiceBlockingStub stub;

        BudgetApprovalHandoff(ChannelRegistry channels) {
            this.stub = BudgetApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.BudgetApprovalService"));
        }

        @Override
        protected void perform(Snapshot row) {
            stub.getBudgetApprovalStatus(GetBudgetApprovalStatusRequest.newBuilder()
                    .setBudgetId(row.correlationId())
                    .build());
        }
    }

    /** Writes rows to acme.audit.v1.AuditEventHistoryService. */
    static final class AuditEventHistoryHandoff extends Handoff {
        private final AuditEventHistoryServiceGrpc.AuditEventHistoryServiceBlockingStub stub;

        AuditEventHistoryHandoff(ChannelRegistry channels) {
            this.stub = AuditEventHistoryServiceGrpc.newBlockingStub(channels.lookup("acme.audit.v1.AuditEventHistoryService"));
        }

        @Override
        protected void perform(Snapshot row) {
            stub.pruneAuditEventVersions(PruneAuditEventVersionsRequest.newBuilder()
                    .setReason(row.correlationId())
                    .setEtag(row.status())
                    .setAuditEventId(row.message())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = FeatureFlagServiceGrpc.newBlockingStub(channels.lookup("acme.featureflags.v1.FeatureFlagService"));
        var found = origin.batchGetFeatureFlags(BatchGetFeatureFlagsRequest.newBuilder().build());
        Snapshot row = new Snapshot(
                found.getResult().getMessage(),
                found.getResult().getCorrelationId(),
                found.getResult().getStatus(),
                found.getPageInfo().getNextPageToken());
        Handoff handoff = new BudgetApprovalHandoff(channels);
        handoff.send(row);
    }
}
