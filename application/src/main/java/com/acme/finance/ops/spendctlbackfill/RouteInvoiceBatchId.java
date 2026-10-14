package com.acme.finance.ops.spendctlbackfill;

import com.acme.careplans.v1.CarePlanCalculationServiceGrpc;
import com.acme.careplans.v1.GetCarePlanRatesRequest;
import com.acme.common.v1.PageRequest;
import com.acme.compliance.v1.ComplianceCaseServiceGrpc;
import com.acme.compliance.v1.GetComplianceCaseRequest;
import com.acme.featureflags.v1.FeatureFlagValidationServiceGrpc;
import com.acme.featureflags.v1.GetFeatureFlagRulesRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.invoicing.v1.InvoiceBatchApprovalServiceGrpc;
import com.acme.invoicing.v1.RejectInvoiceBatchRequest;
import com.acme.suppliers.v1.BrowseSuppliersRequest;
import com.acme.suppliers.v1.SupplierQueryServiceGrpc;

/** Reads acme.invoicing.v1.InvoiceBatchApprovalService/RejectInvoiceBatch and hands what it keeps to the writer of its kind. */
final class RouteInvoiceBatchId {
    private RouteInvoiceBatchId() {}

    /** What the job keeps of each RejectInvoiceBatch response. */
    record Entry(String correlationId, String message, String number, String referenceId) {}

    /** Where the job hands each item. */
    interface Writer {
        void push(Entry item);
    }

    /** Passes items to acme.suppliers.v1.SupplierQueryService. */
    static final class SupplierQueryWriter implements Writer {
        private final SupplierQueryServiceGrpc.SupplierQueryServiceBlockingStub stub;

        SupplierQueryWriter(ChannelRegistry channels) {
            this.stub = SupplierQueryServiceGrpc.newBlockingStub(channels.lookup("acme.suppliers.v1.SupplierQueryService"));
        }

        @Override
        public void push(Entry item) {
            stub.browseSuppliers(BrowseSuppliersRequest.newBuilder()
                    .setOrderBy(item.number())
                    .setFilter(BrowseSuppliersRequest.Filter.newBuilder().setOwnerId(item.message()))
                    .setPage(PageRequest.newBuilder().setPageToken(item.correlationId()))
                    .build());
        }
    }

    /** Passes items to acme.compliance.v1.ComplianceCaseService. */
    static final class ComplianceCaseWriter implements Writer {
        private final ComplianceCaseServiceGrpc.ComplianceCaseServiceBlockingStub stub;

        ComplianceCaseWriter(ChannelRegistry channels) {
            this.stub = ComplianceCaseServiceGrpc.newBlockingStub(channels.lookup("acme.compliance.v1.ComplianceCaseService"));
        }

        @Override
        public void push(Entry item) {
            stub.getComplianceCase(GetComplianceCaseRequest.newBuilder().setComplianceCaseId(item.number()).build());
        }
    }

    /** Writes items to acme.careplans.v1.CarePlanCalculationService. */
    static final class CarePlanCalculationWriter implements Writer {
        private final CarePlanCalculationServiceGrpc.CarePlanCalculationServiceBlockingStub stub;

        CarePlanCalculationWriter(ChannelRegistry channels) {
            this.stub = CarePlanCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.careplans.v1.CarePlanCalculationService"));
        }

        @Override
        public void push(Entry item) {
            stub.getCarePlanRates(GetCarePlanRatesRequest.newBuilder().setCarePlanId(item.message()).build());
        }
    }

    /** Passes items to acme.featureflags.v1.FeatureFlagValidationService. */
    static final class FeatureFlagValidationWriter implements Writer {
        private final FeatureFlagValidationServiceGrpc.FeatureFlagValidationServiceBlockingStub stub;

        FeatureFlagValidationWriter(ChannelRegistry channels) {
            this.stub = FeatureFlagValidationServiceGrpc.newBlockingStub(channels.lookup("acme.featureflags.v1.FeatureFlagValidationService"));
        }

        @Override
        public void push(Entry item) {
            stub.getFeatureFlagRules(GetFeatureFlagRulesRequest.newBuilder().setFeatureFlagId(item.number()).build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = InvoiceBatchApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.invoicing.v1.InvoiceBatchApprovalService"));
        var got = source.rejectInvoiceBatch(RejectInvoiceBatchRequest.newBuilder().setReason("default-route-invoice-batch-id").build());
        Entry item = new Entry(
                Text.normalize(got.getResult().getCorrelationId()),
                Text.normalize(got.getResult().getMessage()),
                Text.normalize(got.getInvoiceBatch().getNumber()),
                got.getOutcome().getReferenceId());
        routeRouteInvoiceBatchId("supplier-query", item, channels);
    }

    /** Hands an item to the writer of its kind. */
    static void routeRouteInvoiceBatchId(String kind, Entry item, ChannelRegistry channels) {
        Writer writer = null;
        switch (kind) {
            case "supplier-query" -> writer = new SupplierQueryWriter(channels);
            case "compliance-case" -> writer = new ComplianceCaseWriter(channels);
            case "care-plan-calculation" -> writer = new CarePlanCalculationWriter(channels);
            case "feature-flag-validation" -> writer = new FeatureFlagValidationWriter(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        }
        writer.push(item);
    }
}
