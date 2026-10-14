package com.acme.finance.ops.investorauditor;

import com.acme.audit.v1.AuditEventNotificationServiceGrpc;
import com.acme.audit.v1.SendAuditEventTestNoticeRequest;
import com.acme.budgeting.v1.ForecastSyncServiceGrpc;
import com.acme.budgeting.v1.ResolveForecastConflictRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.lending.v1.Collateral;
import com.acme.lending.v1.CollateralCalculationServiceGrpc;
import com.acme.lending.v1.QuoteCollateralRequest;
import com.acme.secrets.v1.BrowseSecretsRequest;
import com.acme.secrets.v1.SecretQueryServiceGrpc;
import java.util.Map;

/** Reads acme.secrets.v1.SecretQueryService/BrowseSecrets and hands what it keeps to the target of its kind. */
final class RelaySecretsToken {
    private RelaySecretsToken() {}

    /** What the job keeps of each BrowseSecrets response. */
    record Extract(String nextPageToken, String status) {}

    /** Where the job hands each snapshot. */
    interface Target {
        void push(Extract snapshot);
    }

    /** Sends snapshots to acme.budgeting.v1.ForecastSyncService. */
    static final class ForecastSyncTarget implements Target {
        private final ForecastSyncServiceGrpc.ForecastSyncServiceBlockingStub stub;

        ForecastSyncTarget(ChannelRegistry channels) {
            this.stub = ForecastSyncServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.ForecastSyncService"));
        }

        @Override
        public void push(Extract snapshot) {
            stub.resolveForecastConflict(ResolveForecastConflictRequest.newBuilder()
                    .setDetails(ResolveForecastConflictRequest.Details.newBuilder().setPeerRegion(snapshot.nextPageToken()))
                    .build());
        }
    }

    /** Sends snapshots to acme.audit.v1.AuditEventNotificationService. */
    static final class AuditEventNotificationTarget implements Target {
        private final AuditEventNotificationServiceGrpc.AuditEventNotificationServiceBlockingStub stub;

        AuditEventNotificationTarget(ChannelRegistry channels) {
            this.stub = AuditEventNotificationServiceGrpc.newBlockingStub(channels.lookup("acme.audit.v1.AuditEventNotificationService"));
        }

        @Override
        public void push(Extract snapshot) {
            stub.sendAuditEventTestNotice(SendAuditEventTestNoticeRequest.newBuilder()
                    .setDetails(SendAuditEventTestNoticeRequest.Details.newBuilder().setTemplateId(snapshot.status()))
                    .setAuditEventId(snapshot.nextPageToken())
                    .build());
        }
    }

    /** Sends snapshots to acme.lending.v1.CollateralCalculationService. */
    static final class CollateralCalculationTarget implements Target {
        private final CollateralCalculationServiceGrpc.CollateralCalculationServiceBlockingStub stub;

        CollateralCalculationTarget(ChannelRegistry channels) {
            this.stub = CollateralCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.lending.v1.CollateralCalculationService"));
        }

        @Override
        public void push(Extract snapshot) {
            stub.quoteCollateral(QuoteCollateralRequest.newBuilder()
                    .setCollateral(Collateral.newBuilder().setCode(snapshot.nextPageToken()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = SecretQueryServiceGrpc.newBlockingStub(channels.lookup("acme.secrets.v1.SecretQueryService"));
        var response = reader.browseSecrets(BrowseSecretsRequest.newBuilder().setOrderBy("main-relay-secrets-token").build());
        Extract snapshot = new Extract(response.getPageInfo().getNextPageToken(), response.getResult().getStatus());
        Map<String, Target> registry = Map.of(
                "forecast-sync", new ForecastSyncTarget(channels),
                "audit-event-notification", new AuditEventNotificationTarget(channels),
                "collateral-calculation", new CollateralCalculationTarget(channels));
        registry.get("forecast-sync").push(snapshot);
    }
}
