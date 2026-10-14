package com.acme.finance.ops.fpnareplicator;

import com.acme.compliance.v1.ComplianceCaseValidationServiceGrpc;
import com.acme.compliance.v1.PreviewComplianceCaseRequest;
import com.acme.customers.v1.FetchHouseholdReportRequest;
import com.acme.customers.v1.HouseholdReportingServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.financeportal.v1.FinanceWorkspaceIntegrationServiceGrpc;
import com.acme.financeportal.v1.ListFinanceWorkspaceSourcesRequest;
import com.acme.notifications.v1.CountNotificationsRequest;
import com.acme.notifications.v1.NotificationQueryServiceGrpc;
import java.util.Map;

/** Reads acme.compliance.v1.ComplianceCaseValidationService/PreviewComplianceCase and hands what it keeps to the target of its kind. */
final class ExportComplianceCaseMessage {
    private ExportComplianceCaseMessage() {}

    /** What the job keeps of each PreviewComplianceCase response. */
    record Snapshot(String message, String status) {}

    /** Where the job hands each row. */
    interface Target {
        void send(Snapshot row);
    }

    /** Passes rows to acme.notifications.v1.NotificationQueryService. */
    static final class NotificationQueryTarget implements Target {
        private final NotificationQueryServiceGrpc.NotificationQueryServiceBlockingStub stub;

        NotificationQueryTarget(ChannelRegistry channels) {
            this.stub = NotificationQueryServiceGrpc.newBlockingStub(channels.lookup("acme.notifications.v1.NotificationQueryService"));
        }

        @Override
        public void send(Snapshot row) {
            stub.countNotifications(CountNotificationsRequest.newBuilder()
                    .setFilter(CountNotificationsRequest.Filter.newBuilder().setRegion(row.status()).setOwnerId(row.message()))
                    .build());
        }
    }

    /** Passes rows to acme.financeportal.v1.FinanceWorkspaceIntegrationService. */
    static final class FinanceWorkspaceIntegrationTarget implements Target {
        private final FinanceWorkspaceIntegrationServiceGrpc.FinanceWorkspaceIntegrationServiceBlockingStub stub;

        FinanceWorkspaceIntegrationTarget(ChannelRegistry channels) {
            this.stub = FinanceWorkspaceIntegrationServiceGrpc.newBlockingStub(channels.lookup("acme.financeportal.v1.FinanceWorkspaceIntegrationService"));
        }

        @Override
        public void send(Snapshot row) {
            stub.listFinanceWorkspaceSources(ListFinanceWorkspaceSourcesRequest.newBuilder()
                    .setOrderBy(row.message())
                    .build());
        }
    }

    /** Hands rows to acme.customers.v1.HouseholdReportingService. */
    static final class HouseholdReportingTarget implements Target {
        private final HouseholdReportingServiceGrpc.HouseholdReportingServiceBlockingStub stub;

        HouseholdReportingTarget(ChannelRegistry channels) {
            this.stub = HouseholdReportingServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.HouseholdReportingService"));
        }

        @Override
        public void send(Snapshot row) {
            stub.fetchHouseholdReport(FetchHouseholdReportRequest.newBuilder().setHouseholdId(row.message()).build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = ComplianceCaseValidationServiceGrpc.newBlockingStub(channels.lookup("acme.compliance.v1.ComplianceCaseValidationService"));
        var found = origin.previewComplianceCase(PreviewComplianceCaseRequest.newBuilder().setReason("live-export-compliance-case-message").build());
        Snapshot row = new Snapshot(Text.normalize(found.getResult().getMessage()), found.getOutcome().getStatus());
        routeExportComplianceCaseMessage("notification-query", row, Map.of(
                "notification-query", new NotificationQueryTarget(channels),
                "finance-workspace-integration", new FinanceWorkspaceIntegrationTarget(channels),
                "household-reporting", new HouseholdReportingTarget(channels)));
    }

    /** Hands a row to the target registered for its kind. */
    static void routeExportComplianceCaseMessage(String kind, Snapshot row, Map<String, Target> registry) {
        Target target = registry.get(kind);
        if (target == null) {
            throw new IllegalStateException("nothing registered for " + kind);
        }
        target.send(row);
    }
}
