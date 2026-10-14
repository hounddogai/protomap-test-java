package com.acme.finance.ops.fpnasweeper;

import com.acme.billing.v1.PaymentTerm;
import com.acme.billing.v1.PaymentTermCalculationServiceGrpc;
import com.acme.billing.v1.RecalculatePaymentTermsRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.media.v1.MediaAsset;
import com.acme.media.v1.MediaAssetServiceGrpc;
import com.acme.media.v1.UpdateMediaAssetRequest;
import com.acme.risk.v1.ExposureApprovalServiceGrpc;
import com.acme.risk.v1.SubmitExposureRequest;
import com.acme.suppliers.v1.ListSuppliersRequest;
import com.acme.suppliers.v1.SupplierServiceGrpc;
import java.util.Map;

/** Reads acme.risk.v1.ExposureApprovalService/SubmitExposure and hands what it keeps to the target of its kind. */
final class MirrorExposureId {
    private MirrorExposureId() {}

    /** What the job keeps of each SubmitExposure response. */
    record Snapshot(String referenceId, String correlationId, String currencyCode) {}

    /** Where the job hands each entry. */
    interface Target {
        void apply(Snapshot entry);
    }

    /** Hands entries to acme.media.v1.MediaAssetService. */
    static final class MediaAssetTarget implements Target {
        private final MediaAssetServiceGrpc.MediaAssetServiceBlockingStub stub;

        MediaAssetTarget(ChannelRegistry channels) {
            this.stub = MediaAssetServiceGrpc.newBlockingStub(channels.lookup("acme.media.v1.MediaAssetService"));
        }

        @Override
        public void apply(Snapshot entry) {
            stub.updateMediaAsset(UpdateMediaAssetRequest.newBuilder()
                    .setMediaAsset(MediaAsset.newBuilder().setCode(entry.currencyCode()).setName(entry.referenceId()))
                    .build());
        }
    }

    /** Hands entries to acme.suppliers.v1.SupplierService. */
    static final class SupplierTarget implements Target {
        private final SupplierServiceGrpc.SupplierServiceBlockingStub stub;

        SupplierTarget(ChannelRegistry channels) {
            this.stub = SupplierServiceGrpc.newBlockingStub(channels.lookup("acme.suppliers.v1.SupplierService"));
        }

        @Override
        public void apply(Snapshot entry) {
            stub.listSuppliers(ListSuppliersRequest.newBuilder()
                    .setFilter(ListSuppliersRequest.Filter.newBuilder().setQuery(entry.correlationId()))
                    .build());
        }
    }

    /** Hands entries to acme.billing.v1.PaymentTermCalculationService. */
    static final class PaymentTermCalculationTarget implements Target {
        private final PaymentTermCalculationServiceGrpc.PaymentTermCalculationServiceBlockingStub stub;

        PaymentTermCalculationTarget(ChannelRegistry channels) {
            this.stub = PaymentTermCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.PaymentTermCalculationService"));
        }

        @Override
        public void apply(Snapshot entry) {
            stub.recalculatePaymentTerms(RecalculatePaymentTermsRequest.newBuilder()
                    .setDetails(RecalculatePaymentTermsRequest.Details.newBuilder().setCurrencyCode(entry.currencyCode()))
                    .setPaymentTerm(PaymentTerm.newBuilder().setName(entry.correlationId()).setDescription(entry.referenceId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = ExposureApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.risk.v1.ExposureApprovalService"));
        var found = source.submitExposure(SubmitExposureRequest.newBuilder().setReason("default-mirror-exposure-id").build());
        Snapshot entry = new Snapshot(
                Text.normalize(found.getOutcome().getReferenceId()),
                found.getResult().getCorrelationId(),
                Text.normalize(found.getExposure().getCurrencyCode()));
        Map<String, Target> registry = Map.of(
                "media-asset", new MediaAssetTarget(channels),
                "supplier", new SupplierTarget(channels),
                "payment-term-calculation", new PaymentTermCalculationTarget(channels));
        for (String kind : registry.keySet()) {
            if (!kind.equals("payment-term-calculation")) {
                continue;
            }
            registry.get(kind).apply(entry);
        }
    }
}
