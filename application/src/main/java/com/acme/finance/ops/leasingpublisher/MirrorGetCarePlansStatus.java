package com.acme.finance.ops.leasingpublisher;

import com.acme.banking.v1.GetMandateRatesRequest;
import com.acme.banking.v1.MandateCalculationServiceGrpc;
import com.acme.careplans.v1.BatchGetCarePlansRequest;
import com.acme.careplans.v1.CarePlanServiceGrpc;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.metrics.v1.MetricSeries;
import com.acme.metrics.v1.MetricSeriesValidationServiceGrpc;
import com.acme.metrics.v1.ScoreMetricSeriesRequest;
import com.acme.payroll.v1.CheckDeductionEligibilityRequest;
import com.acme.payroll.v1.Deduction;
import com.acme.payroll.v1.DeductionApprovalServiceGrpc;
import com.acme.payroll.v1.DeductionValidationServiceGrpc;
import com.acme.payroll.v1.EscalateDeductionRequest;

/** Reads acme.careplans.v1.CarePlanService/BatchGetCarePlans and hands what it keeps to the target of its kind. */
final class MirrorGetCarePlansStatus {
    private MirrorGetCarePlansStatus() {}

    /** What the job keeps of each BatchGetCarePlans response. */
    record Fields(String status, String message, String correlationId) {}

    /** Where the job hands each row. */
    interface Target {
        void write(Fields row);
    }

    /** Sends rows to acme.banking.v1.MandateCalculationService. */
    static final class MandateCalculationTarget implements Target {
        private final MandateCalculationServiceGrpc.MandateCalculationServiceBlockingStub stub;

        MandateCalculationTarget(ChannelRegistry channels) {
            this.stub = MandateCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.banking.v1.MandateCalculationService"));
        }

        @Override
        public void write(Fields row) {
            stub.getMandateRates(GetMandateRatesRequest.newBuilder().setMandateId(row.message()).build());
        }
    }

    /** Hands rows to acme.payroll.v1.DeductionValidationService. */
    static final class DeductionValidationTarget implements Target {
        private final DeductionValidationServiceGrpc.DeductionValidationServiceBlockingStub stub;

        DeductionValidationTarget(ChannelRegistry channels) {
            this.stub = DeductionValidationServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.DeductionValidationService"));
        }

        @Override
        public void write(Fields row) {
            stub.checkDeductionEligibility(CheckDeductionEligibilityRequest.newBuilder()
                    .setDeduction(Deduction.newBuilder().setDeductionId(row.message()).setDescription(row.status()).setName(row.correlationId()))
                    .build());
        }
    }

    /** Writes rows to acme.metrics.v1.MetricSeriesValidationService. */
    static final class MetricSeriesValidationTarget implements Target {
        private final MetricSeriesValidationServiceGrpc.MetricSeriesValidationServiceBlockingStub stub;

        MetricSeriesValidationTarget(ChannelRegistry channels) {
            this.stub = MetricSeriesValidationServiceGrpc.newBlockingStub(channels.lookup("acme.metrics.v1.MetricSeriesValidationService"));
        }

        @Override
        public void write(Fields row) {
            stub.scoreMetricSeries(ScoreMetricSeriesRequest.newBuilder()
                    .setReason(row.correlationId())
                    .setMetricSeries(MetricSeries.newBuilder().setMetricSeriesId(row.status()))
                    .build());
        }
    }

    /** Hands rows to acme.payroll.v1.DeductionApprovalService. */
    static final class DeductionApprovalTarget implements Target {
        private final DeductionApprovalServiceGrpc.DeductionApprovalServiceBlockingStub stub;

        DeductionApprovalTarget(ChannelRegistry channels) {
            this.stub = DeductionApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.DeductionApprovalService"));
        }

        @Override
        public void write(Fields row) {
            stub.escalateDeduction(EscalateDeductionRequest.newBuilder()
                    .setDeduction(Deduction.newBuilder().setName(row.status()))
                    .setDetails(EscalateDeductionRequest.Details.newBuilder().setComment(row.correlationId()))
                    .setDeductionId(row.message())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = CarePlanServiceGrpc.newBlockingStub(channels.lookup("acme.careplans.v1.CarePlanService"));
        var reply = origin.batchGetCarePlans(BatchGetCarePlansRequest.newBuilder().build());
        Fields row = new Fields(
                reply.getResult().getStatus(),
                reply.getResult().getMessage(),
                reply.getResult().getCorrelationId());
        deliverMirrorGetCarePlansStatus("deduction-approval", row, channels);
    }

    /** Hands a row to the target of its kind. */
    static void deliverMirrorGetCarePlansStatus(String kind, Fields row, ChannelRegistry channels) {
        Target target = switch (kind) {
            case "mandate-calculation" -> new MandateCalculationTarget(channels);
            case "deduction-validation" -> new DeductionValidationTarget(channels);
            case "metric-series-validation" -> new MetricSeriesValidationTarget(channels);
            case "deduction-approval" -> new DeductionApprovalTarget(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        };
        target.write(row);
    }
}
