package com.acme.finance.ops.spendctlbackfill;

import com.acme.assets.v1.CalculateFixedAssetRequest;
import com.acme.assets.v1.FixedAssetCalculationServiceGrpc;
import com.acme.budgeting.v1.CancelVarianceImportRequest;
import com.acme.budgeting.v1.VarianceImportServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;

/** Reads acme.budgeting.v1.VarianceImportService/CancelVarianceImport and hands what it keeps to acme.assets.v1.FixedAssetCalculationService. */
final class CarryVarianceImportId {
    private CarryVarianceImportId() {}

    /** What the job keeps of each CancelVarianceImport response. */
    record Row(String correlationId, String message, String status) {}

    /** Passes entries to acme.assets.v1.FixedAssetCalculationService. */
    static final class FixedAssetCalculationSink {
        private final FixedAssetCalculationServiceGrpc.FixedAssetCalculationServiceBlockingStub stub;

        FixedAssetCalculationSink(ChannelRegistry channels) {
            this.stub = FixedAssetCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.FixedAssetCalculationService"));
        }

        void push(Row entry) {
            stub.calculateFixedAsset(CalculateFixedAssetRequest.newBuilder()
                    .setReason(entry.correlationId())
                    .setDetails(CalculateFixedAssetRequest.Details.newBuilder().setCurrencyCode(entry.message()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = VarianceImportServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.VarianceImportService"));
        var reply = origin.cancelVarianceImport(CancelVarianceImportRequest.newBuilder().setVarianceId("main-carry-variance-import-id").build());
        Row entry = new Row(
                reply.getResult().getCorrelationId(),
                Text.normalize(reply.getOutcome().getMessage()),
                reply.getOutcome().getStatus());
        new FixedAssetCalculationSink(channels).push(entry);
    }
}
