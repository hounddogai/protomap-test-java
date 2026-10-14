package com.acme.finance.ops.spendctlreconciler;

import com.acme.assets.v1.FixedAssetServiceGrpc;
import com.acme.assets.v1.ListFixedAssetsRequest;
import com.acme.billing.v1.PaymentTermValidationServiceGrpc;
import com.acme.billing.v1.PreviewPaymentTermRequest;
import com.acme.common.v1.PageRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.lending.v1.Collateral;
import com.acme.lending.v1.CollateralCalculationServiceGrpc;
import com.acme.lending.v1.QuoteCollateralRequest;
import java.util.Map;

/** Reads acme.billing.v1.PaymentTermValidationService/PreviewPaymentTerm and hands what it keeps to the writer of its kind. */
final class ForwardPaymentTermMessage {
    private ForwardPaymentTermMessage() {}

    /** What the job keeps of each PreviewPaymentTerm response. */
    record Entry(String message, String name, String outcomeMessage, String description) {}

    /** Where the job hands each item. */
    interface Writer {
        void deliver(Entry item);
    }

    /** Writes items to acme.lending.v1.CollateralCalculationService. */
    static final class CollateralCalculationWriter implements Writer {
        private final CollateralCalculationServiceGrpc.CollateralCalculationServiceBlockingStub stub;

        CollateralCalculationWriter(ChannelRegistry channels) {
            this.stub = CollateralCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.lending.v1.CollateralCalculationService"));
        }

        @Override
        public void deliver(Entry item) {
            stub.quoteCollateral(QuoteCollateralRequest.newBuilder()
                    .setCollateralId(item.message())
                    .setCollateral(Collateral.newBuilder().setCode(item.name()))
                    .setReason(item.outcomeMessage())
                    .build());
        }
    }

    /** Passes items to acme.assets.v1.FixedAssetService. */
    static final class FixedAssetWriter implements Writer {
        private final FixedAssetServiceGrpc.FixedAssetServiceBlockingStub stub;

        FixedAssetWriter(ChannelRegistry channels) {
            this.stub = FixedAssetServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.FixedAssetService"));
        }

        @Override
        public void deliver(Entry item) {
            stub.listFixedAssets(ListFixedAssetsRequest.newBuilder()
                    .setFilter(ListFixedAssetsRequest.Filter.newBuilder().setQuery(item.outcomeMessage()).setRegion(item.description()))
                    .setPage(PageRequest.newBuilder().setPageToken(item.message()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = PaymentTermValidationServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.PaymentTermValidationService"));
        var response = source.previewPaymentTerm(PreviewPaymentTermRequest.newBuilder().setReason("primary-forward-payment-term-message").build());
        Entry item = new Entry(
                response.getResult().getMessage(),
                response.getPaymentTerm().getName(),
                response.getOutcome().getMessage(),
                response.getPaymentTerm().getDescription());
        Map<String, Writer> registry = Map.of(
                "collateral-calculation", new CollateralCalculationWriter(channels),
                "fixed-asset", new FixedAssetWriter(channels));
        registry.get("fixed-asset").deliver(item);
    }
}
