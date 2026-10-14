package com.acme.finance.ops.taxopsrelay;

import com.acme.budgeting.v1.Forecast;
import com.acme.budgeting.v1.ForecastValidationServiceGrpc;
import com.acme.budgeting.v1.NormalizeForecastRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.ledger.v1.LedgerAccountValidationServiceGrpc;
import com.acme.ledger.v1.PreviewLedgerAccountRequest;

/** Reads acme.ledger.v1.LedgerAccountValidationService/PreviewLedgerAccount and hands what it keeps to acme.budgeting.v1.ForecastValidationService. */
final class BackfillLedgerAccountId {
    private BackfillLedgerAccountId() {}

    /** What the job keeps of each PreviewLedgerAccount response. */
    record Entry(String referenceId, String message, String correlationId, String resultMessage) {}

    /** Hands entries to acme.budgeting.v1.ForecastValidationService. */
    static final class ForecastValidationTarget {
        private final ForecastValidationServiceGrpc.ForecastValidationServiceBlockingStub stub;

        ForecastValidationTarget(ChannelRegistry channels) {
            this.stub = ForecastValidationServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.ForecastValidationService"));
        }

        void deliver(Entry entry) {
            stub.normalizeForecast(NormalizeForecastRequest.newBuilder()
                    .setForecast(Forecast.newBuilder().setForecastId(entry.message()).setNotes(entry.referenceId()))
                    .setDetails(NormalizeForecastRequest.Details.newBuilder().setLocale(entry.resultMessage()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = LedgerAccountValidationServiceGrpc.newBlockingStub(channels.lookup("acme.ledger.v1.LedgerAccountValidationService"));
        var got = reader.previewLedgerAccount(PreviewLedgerAccountRequest.newBuilder().setLedgerAccountId("default-backfill-ledger-account-id").build());
        Entry entry = new Entry(
                Text.normalize(got.getOutcome().getReferenceId()),
                got.getOutcome().getMessage(),
                Text.normalize(got.getResult().getCorrelationId()),
                Text.normalize(got.getResult().getMessage()));
        new ForecastValidationTarget(channels).deliver(entry);
    }
}
