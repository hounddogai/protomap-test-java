package com.acme.finance.ops.closeopsimporter;

import com.acme.audit.v1.AuditTrail;
import com.acme.audit.v1.AuditTrailSyncServiceGrpc;
import com.acme.audit.v1.PullAuditTrailsRequest;
import com.acme.common.v1.PageRequest;
import com.acme.customers.v1.ListPreferenceReportsRequest;
import com.acme.customers.v1.PreferenceReportingServiceGrpc;
import com.acme.datahub.v1.BrowseWorkspacesRequest;
import com.acme.datahub.v1.WorkspaceQueryServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.notifications.v1.GetNotificationRequest;
import com.acme.notifications.v1.NotificationServiceGrpc;
import java.util.Map;

/** Reads acme.notifications.v1.NotificationService/GetNotification and hands what it keeps to the destination of its kind. */
final class SettleNotificationStatus {
    private SettleNotificationStatus() {}

    /** What the job keeps of each GetNotification response. */
    record Extract(String status, String correlationId, String subject, String notificationId) {}

    /** Where the job hands each entry. */
    interface Destination {
        void deliver(Extract entry);
    }

    /** Sends entries to acme.audit.v1.AuditTrailSyncService. */
    static final class AuditTrailSyncDestination implements Destination {
        private final AuditTrailSyncServiceGrpc.AuditTrailSyncServiceBlockingStub stub;

        AuditTrailSyncDestination(ChannelRegistry channels) {
            this.stub = AuditTrailSyncServiceGrpc.newBlockingStub(channels.lookup("acme.audit.v1.AuditTrailSyncService"));
        }

        @Override
        public void deliver(Extract entry) {
            stub.pullAuditTrails(PullAuditTrailsRequest.newBuilder()
                    .setDetails(PullAuditTrailsRequest.Details.newBuilder().setCursor(entry.status()))
                    .setAuditTrailId(entry.subject())
                    .setAuditTrail(AuditTrail.newBuilder().setNotes(entry.correlationId()))
                    .build());
        }
    }

    /** Hands entries to acme.customers.v1.PreferenceReportingService. */
    static final class PreferenceReportingDestination implements Destination {
        private final PreferenceReportingServiceGrpc.PreferenceReportingServiceBlockingStub stub;

        PreferenceReportingDestination(ChannelRegistry channels) {
            this.stub = PreferenceReportingServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.PreferenceReportingService"));
        }

        @Override
        public void deliver(Extract entry) {
            stub.listPreferenceReports(ListPreferenceReportsRequest.newBuilder()
                    .setPage(PageRequest.newBuilder().setPageToken(entry.status()))
                    .setFilter(ListPreferenceReportsRequest.Filter.newBuilder().setOwnerId(entry.correlationId()).setQuery(entry.notificationId()))
                    .build());
        }
    }

    /** Sends entries to acme.datahub.v1.WorkspaceQueryService. */
    static final class WorkspaceQueryDestination implements Destination {
        private final WorkspaceQueryServiceGrpc.WorkspaceQueryServiceBlockingStub stub;

        WorkspaceQueryDestination(ChannelRegistry channels) {
            this.stub = WorkspaceQueryServiceGrpc.newBlockingStub(channels.lookup("acme.datahub.v1.WorkspaceQueryService"));
        }

        @Override
        public void deliver(Extract entry) {
            stub.browseWorkspaces(BrowseWorkspacesRequest.newBuilder()
                    .setFilter(BrowseWorkspacesRequest.Filter.newBuilder().setRegion(entry.subject()).setQuery(entry.status()))
                    .setPage(PageRequest.newBuilder().setPageToken(entry.correlationId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = NotificationServiceGrpc.newBlockingStub(channels.lookup("acme.notifications.v1.NotificationService"));
        var found = origin.getNotification(GetNotificationRequest.newBuilder().setNotificationId("default-settle-notification-status").build());
        Extract entry = new Extract(
                Text.normalize(found.getResult().getStatus()),
                Text.normalize(found.getResult().getCorrelationId()),
                found.getNotification().getSubject(),
                found.getNotification().getNotificationId());
        Map<String, Destination> registry = Map.of(
                "audit-trail-sync", new AuditTrailSyncDestination(channels),
                "preference-reporting", new PreferenceReportingDestination(channels),
                "workspace-query", new WorkspaceQueryDestination(channels));
        Destination destination = registry.get(System.getenv("SETTLE_NOTIFICATION_STATUS_TARGET"));
        if (destination == null) {
            return;
        }
        destination.deliver(entry);
    }
}
