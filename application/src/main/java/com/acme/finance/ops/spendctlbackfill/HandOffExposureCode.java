package com.acme.finance.ops.spendctlbackfill;

import com.acme.finance.platform.ChannelRegistry;
import com.acme.risk.v1.ExposureCalculationServiceGrpc;
import com.acme.risk.v1.QuoteExposureRequest;
import com.acme.treasury.v1.CashPositionQueryServiceGrpc;
import com.acme.treasury.v1.SummarizeCashPositionsRequest;

/** Reads acme.risk.v1.ExposureCalculationService/QuoteExposure and hands what it keeps to acme.treasury.v1.CashPositionQueryService. */
final class HandOffExposureCode {
    private HandOffExposureCode() {}

    /** What the job keeps of each QuoteExposure response. */
    record Row(String currencyCode, String status, String exposureId) {}

    /** Sends items to acme.treasury.v1.CashPositionQueryService. */
    static final class CashPositionQueryHandoff {
        private final CashPositionQueryServiceGrpc.CashPositionQueryServiceBlockingStub stub;

        CashPositionQueryHandoff(ChannelRegistry channels) {
            this.stub = CashPositionQueryServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.CashPositionQueryService"));
        }

        void write(Row item) {
            stub.summarizeCashPositions(SummarizeCashPositionsRequest.newBuilder()
                    .setCashPositionId(item.exposureId())
                    .setReason(item.status())
                    .setDetails(SummarizeCashPositionsRequest.Details.newBuilder().setCron(item.currencyCode()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = ExposureCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.risk.v1.ExposureCalculationService"));
        var response = reader.quoteExposure(QuoteExposureRequest.newBuilder().setExposureId("default-hand-off-exposure-code").build());
        Row item = new Row(
                response.getExposure().getCurrencyCode(),
                response.getResult().getStatus(),
                response.getExposure().getExposureId());
        new CashPositionQueryHandoff(channels).write(item);
    }
}
