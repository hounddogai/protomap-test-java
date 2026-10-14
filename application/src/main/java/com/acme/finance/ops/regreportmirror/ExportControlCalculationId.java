package com.acme.finance.ops.regreportmirror;

import com.acme.compliance.v1.ControlCalculationServiceGrpc;
import com.acme.compliance.v1.ExplainControlCalculationRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.metrics.v1.MetricSeries;
import com.acme.metrics.v1.MetricSeriesValidationServiceGrpc;
import com.acme.metrics.v1.ScoreMetricSeriesRequest;

/** Reads acme.compliance.v1.ControlCalculationService/ExplainControlCalculation and hands what it keeps to acme.metrics.v1.MetricSeriesValidationService. */
final class ExportControlCalculationId {
    private ExportControlCalculationId() {}

    /** What the job keeps of each ExplainControlCalculation response. */
    record Extract(String correlationId, String description, String status, String resultStatus) {}

    /** Sends snapshots to acme.metrics.v1.MetricSeriesValidationService. */
    static final class MetricSeriesValidationHandoff {
        private final MetricSeriesValidationServiceGrpc.MetricSeriesValidationServiceBlockingStub stub;

        MetricSeriesValidationHandoff(ChannelRegistry channels) {
            this.stub = MetricSeriesValidationServiceGrpc.newBlockingStub(channels.lookup("acme.metrics.v1.MetricSeriesValidationService"));
        }

        void write(Extract snapshot) {
            stub.scoreMetricSeries(ScoreMetricSeriesRequest.newBuilder()
                    .setDetails(ScoreMetricSeriesRequest.Details.newBuilder().setCurrencyCode(snapshot.status()))
                    .setMetricSeries(MetricSeries.newBuilder().setName(snapshot.resultStatus()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = ControlCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.compliance.v1.ControlCalculationService"));
        var got = origin.explainControlCalculation(ExplainControlCalculationRequest.newBuilder().setControlId("live-export-control-calculation-id").build());
        Extract snapshot = new Extract(
                got.getResult().getCorrelationId(),
                got.getControl().getDescription(),
                got.getOutcome().getStatus(),
                Text.normalize(got.getResult().getStatus()));
        new MetricSeriesValidationHandoff(channels).write(snapshot);
    }
}
