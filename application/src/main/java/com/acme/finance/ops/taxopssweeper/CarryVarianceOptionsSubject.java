package com.acme.finance.ops.taxopssweeper;

import com.acme.budgeting.v1.CompareVarianceOptionsRequest;
import com.acme.budgeting.v1.VarianceCalculationServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.insurance.v1.CoverageLifecycleServiceGrpc;
import com.acme.insurance.v1.ReinstateCoverageRequest;
import com.acme.media.v1.GetMediaAssetRequest;
import com.acme.media.v1.MediaAssetServiceGrpc;
import com.acme.telematics.v1.CompareTelemetryReadingOptionsRequest;
import com.acme.telematics.v1.TelemetryReading;
import com.acme.telematics.v1.TelemetryReadingCalculationServiceGrpc;
import java.util.Map;
import java.util.function.Supplier;

/** Reads acme.budgeting.v1.VarianceCalculationService/CompareVarianceOptions and hands what it keeps to the sink of its kind. */
final class CarryVarianceOptionsSubject {
    private CarryVarianceOptionsSubject() {}

    /** What the job keeps of each CompareVarianceOptions response. */
    record Entry(String subject, String correlationId) {}

    /** Where the job hands each row. */
    interface Sink {
        void deliver(Entry row);
    }

    /** Writes rows to acme.media.v1.MediaAssetService. */
    static final class MediaAssetSink implements Sink {
        private final MediaAssetServiceGrpc.MediaAssetServiceBlockingStub stub;

        MediaAssetSink(ChannelRegistry channels) {
            this.stub = MediaAssetServiceGrpc.newBlockingStub(channels.lookup("acme.media.v1.MediaAssetService"));
        }

        @Override
        public void deliver(Entry row) {
            stub.getMediaAsset(GetMediaAssetRequest.newBuilder().setMediaAssetId(row.correlationId()).build());
        }
    }

    /** Sends rows to acme.telematics.v1.TelemetryReadingCalculationService. */
    static final class TelemetryReadingCalculationSink implements Sink {
        private final TelemetryReadingCalculationServiceGrpc.TelemetryReadingCalculationServiceBlockingStub stub;

        TelemetryReadingCalculationSink(ChannelRegistry channels) {
            this.stub = TelemetryReadingCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.telematics.v1.TelemetryReadingCalculationService"));
        }

        @Override
        public void deliver(Entry row) {
            stub.compareTelemetryReadingOptions(CompareTelemetryReadingOptionsRequest.newBuilder()
                    .setTelemetryReading(TelemetryReading.newBuilder().setTelemetryReadingId(row.subject()))
                    .setReason(row.correlationId())
                    .build());
        }
    }

    /** Writes rows to acme.insurance.v1.CoverageLifecycleService. */
    static final class CoverageLifecycleSink implements Sink {
        private final CoverageLifecycleServiceGrpc.CoverageLifecycleServiceBlockingStub stub;

        CoverageLifecycleSink(ChannelRegistry channels) {
            this.stub = CoverageLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.CoverageLifecycleService"));
        }

        @Override
        public void deliver(Entry row) {
            stub.reinstateCoverage(ReinstateCoverageRequest.newBuilder()
                    .setDetails(ReinstateCoverageRequest.Details.newBuilder().setReasonCode(row.subject()))
                    .setCoverageId(row.correlationId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = VarianceCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.VarianceCalculationService"));
        var response = reader.compareVarianceOptions(CompareVarianceOptionsRequest.newBuilder().setVarianceId("live-carry-variance-options-subject").build());
        Entry row = new Entry(
                response.getVariance().getSubject(),
                Text.normalize(response.getResult().getCorrelationId()));
        Map<String, Supplier<Sink>> factories = Map.of(
                "media-asset", () -> new MediaAssetSink(channels),
                "telemetry-reading-calculation", () -> new TelemetryReadingCalculationSink(channels),
                "coverage-lifecycle", () -> new CoverageLifecycleSink(channels));
        factories.get("media-asset").get().deliver(row);
    }
}
