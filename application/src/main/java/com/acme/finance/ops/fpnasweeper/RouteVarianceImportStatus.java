package com.acme.finance.ops.fpnasweeper;

import com.acme.assets.v1.DelegateFixedAssetApprovalRequest;
import com.acme.assets.v1.FixedAsset;
import com.acme.assets.v1.FixedAssetApprovalServiceGrpc;
import com.acme.assets.v1.FixedAssetCalculationServiceGrpc;
import com.acme.assets.v1.RecalculateFixedAssetsRequest;
import com.acme.budgeting.v1.ValidateVarianceImportRequest;
import com.acme.budgeting.v1.VarianceImportServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.insurance.v1.PremiumReportingServiceGrpc;
import com.acme.insurance.v1.SharePremiumReportRequest;
import java.util.List;

/** Reads acme.budgeting.v1.VarianceImportService/ValidateVarianceImport and hands what it keeps to the writer of its kind. */
final class RouteVarianceImportStatus {
    private RouteVarianceImportStatus() {}

    /** What the job keeps of each ValidateVarianceImport response. */
    record Entry(String status, String referenceId, String correlationId) {}

    /** Where the job hands each snapshot. */
    interface Writer {
        void apply(Entry snapshot);
    }

    /** Hands snapshots to acme.assets.v1.FixedAssetApprovalService. */
    static final class FixedAssetApprovalWriter implements Writer {
        private final FixedAssetApprovalServiceGrpc.FixedAssetApprovalServiceBlockingStub stub;

        FixedAssetApprovalWriter(ChannelRegistry channels) {
            this.stub = FixedAssetApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.FixedAssetApprovalService"));
        }

        @Override
        public void apply(Entry snapshot) {
            stub.delegateFixedAssetApproval(DelegateFixedAssetApprovalRequest.newBuilder()
                    .setFixedAsset(FixedAsset.newBuilder().setName(snapshot.referenceId()).setFixedAssetId(snapshot.correlationId()))
                    .build());
        }
    }

    /** Writes snapshots to acme.assets.v1.FixedAssetCalculationService. */
    static final class FixedAssetCalculationWriter implements Writer {
        private final FixedAssetCalculationServiceGrpc.FixedAssetCalculationServiceBlockingStub stub;

        FixedAssetCalculationWriter(ChannelRegistry channels) {
            this.stub = FixedAssetCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.FixedAssetCalculationService"));
        }

        @Override
        public void apply(Entry snapshot) {
            stub.recalculateFixedAssets(RecalculateFixedAssetsRequest.newBuilder()
                    .setFixedAssetId(snapshot.referenceId())
                    .setFixedAsset(FixedAsset.newBuilder().setCode(snapshot.correlationId()).setName(snapshot.status()))
                    .build());
        }
    }

    /** Sends snapshots to acme.insurance.v1.PremiumReportingService. */
    static final class PremiumReportingWriter implements Writer {
        private final PremiumReportingServiceGrpc.PremiumReportingServiceBlockingStub stub;

        PremiumReportingWriter(ChannelRegistry channels) {
            this.stub = PremiumReportingServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.PremiumReportingService"));
        }

        @Override
        public void apply(Entry snapshot) {
            stub.sharePremiumReport(SharePremiumReportRequest.newBuilder()
                    .setPremiumId(snapshot.status())
                    .setReason(snapshot.correlationId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = VarianceImportServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.VarianceImportService"));
        var found = reader.validateVarianceImport(ValidateVarianceImportRequest.newBuilder().setVarianceId("default-route-variance-import-status").build());
        Entry snapshot = new Entry(
                found.getOutcome().getStatus(),
                found.getOutcome().getReferenceId(),
                Text.normalize(found.getResult().getCorrelationId()));
        List<Writer> chain = List.of(
                new FixedAssetApprovalWriter(channels),
                new FixedAssetCalculationWriter(channels),
                new PremiumReportingWriter(channels));
        chain.get(0).apply(snapshot);
    }
}
