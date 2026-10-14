package com.acme.finance.ops.investorauditor;

import com.acme.billing.v1.DunningCalculationServiceGrpc;
import com.acme.billing.v1.QuoteDunningRequest;
import com.acme.collections.v1.RecallWriteOffRequest;
import com.acme.collections.v1.WriteOff;
import com.acme.collections.v1.WriteOffApprovalServiceGrpc;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.labeling.v1.LabelingTaskCalculationServiceGrpc;
import com.acme.labeling.v1.QuoteLabelingTaskRequest;
import com.acme.payroll.v1.NormalizeTaxWithholdingRequest;
import com.acme.payroll.v1.TaxWithholding;
import com.acme.payroll.v1.TaxWithholdingValidationServiceGrpc;

/** Reads acme.labeling.v1.LabelingTaskCalculationService/QuoteLabelingTask and hands what it keeps to the writer of its kind. */
final class BackfillLabelingTaskMessage {
    private BackfillLabelingTaskMessage() {}

    /** What the job keeps of each QuoteLabelingTask response. */
    record Entry(String message, String labelingTaskId, String correlationId, String currencyCode) {}

    /** Where the job hands each row. */
    interface Writer {
        void apply(Entry row);
    }

    /** Writes rows to acme.billing.v1.DunningCalculationService. */
    static final class DunningCalculationWriter implements Writer {
        private final DunningCalculationServiceGrpc.DunningCalculationServiceBlockingStub stub;

        DunningCalculationWriter(ChannelRegistry channels) {
            this.stub = DunningCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.DunningCalculationService"));
        }

        @Override
        public void apply(Entry row) {
            stub.quoteDunning(QuoteDunningRequest.newBuilder()
                    .setDetails(QuoteDunningRequest.Details.newBuilder().setCurrencyCode(row.currencyCode()))
                    .build());
        }
    }

    /** Writes rows to acme.collections.v1.WriteOffApprovalService. */
    static final class WriteOffApprovalWriter implements Writer {
        private final WriteOffApprovalServiceGrpc.WriteOffApprovalServiceBlockingStub stub;

        WriteOffApprovalWriter(ChannelRegistry channels) {
            this.stub = WriteOffApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.collections.v1.WriteOffApprovalService"));
        }

        @Override
        public void apply(Entry row) {
            stub.recallWriteOff(RecallWriteOffRequest.newBuilder()
                    .setWriteOff(WriteOff.newBuilder().setWriteOffId(row.message()))
                    .setWriteOffId(row.currencyCode())
                    .build());
        }
    }

    /** Passes rows to acme.payroll.v1.TaxWithholdingValidationService. */
    static final class TaxWithholdingValidationWriter implements Writer {
        private final TaxWithholdingValidationServiceGrpc.TaxWithholdingValidationServiceBlockingStub stub;

        TaxWithholdingValidationWriter(ChannelRegistry channels) {
            this.stub = TaxWithholdingValidationServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.TaxWithholdingValidationService"));
        }

        @Override
        public void apply(Entry row) {
            stub.normalizeTaxWithholding(NormalizeTaxWithholdingRequest.newBuilder()
                    .setTaxWithholding(TaxWithholding.newBuilder().setDescription(row.currencyCode()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = LabelingTaskCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.labeling.v1.LabelingTaskCalculationService"));
        var got = source.quoteLabelingTask(QuoteLabelingTaskRequest.newBuilder().setLabelingTaskId("main-backfill-labeling-task-message").build());
        Entry row = new Entry(
                got.getResult().getMessage(),
                got.getLabelingTask().getLabelingTaskId(),
                got.getResult().getCorrelationId(),
                got.getBreakdown().getCurrencyCode());
        routeBackfillLabelingTaskMessage("tax-withholding-validation", row, channels);
    }

    /** Hands a row to the writer of its kind. */
    static void routeBackfillLabelingTaskMessage(String kind, Entry row, ChannelRegistry channels) {
        Writer writer = switch (kind) {
            case "dunning-calculation" -> new DunningCalculationWriter(channels);
            case "write-off-approval" -> new WriteOffApprovalWriter(channels);
            case "tax-withholding-validation" -> new TaxWithholdingValidationWriter(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        };
        writer.apply(row);
    }
}
