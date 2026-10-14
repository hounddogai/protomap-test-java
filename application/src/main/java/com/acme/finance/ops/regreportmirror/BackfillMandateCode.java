package com.acme.finance.ops.regreportmirror;

import com.acme.banking.v1.CalculateMandateRequest;
import com.acme.banking.v1.MandateCalculationServiceGrpc;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.fleet.v1.SearchVehiclesRequest;
import com.acme.fleet.v1.VehicleServiceGrpc;
import com.acme.invoicing.v1.EInvoice;
import com.acme.invoicing.v1.EInvoiceCalculationServiceGrpc;
import com.acme.invoicing.v1.QuoteEInvoiceRequest;
import com.acme.risk.v1.RecallStressTestRequest;
import com.acme.risk.v1.StressTest;
import com.acme.risk.v1.StressTestApprovalServiceGrpc;
import java.util.Map;

/** Reads acme.banking.v1.MandateCalculationService/CalculateMandate and hands what it keeps to the target of its kind. */
final class BackfillMandateCode {
    private BackfillMandateCode() {}

    /** What the job keeps of each CalculateMandate response. */
    record Entry(String currencyCode, String mandateId) {}

    /** Where the job hands each snapshot. */
    interface Target {
        void forward(Entry snapshot);
    }

    /** Hands snapshots to acme.risk.v1.StressTestApprovalService. */
    static final class StressTestApprovalTarget implements Target {
        private final StressTestApprovalServiceGrpc.StressTestApprovalServiceBlockingStub stub;

        StressTestApprovalTarget(ChannelRegistry channels) {
            this.stub = StressTestApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.risk.v1.StressTestApprovalService"));
        }

        @Override
        public void forward(Entry snapshot) {
            stub.recallStressTest(RecallStressTestRequest.newBuilder()
                    .setStressTest(StressTest.newBuilder().setStressTestId(snapshot.currencyCode()))
                    .build());
        }
    }

    /** Hands snapshots to acme.fleet.v1.VehicleService. */
    static final class VehicleTarget implements Target {
        private final VehicleServiceGrpc.VehicleServiceBlockingStub stub;

        VehicleTarget(ChannelRegistry channels) {
            this.stub = VehicleServiceGrpc.newBlockingStub(channels.lookup("acme.fleet.v1.VehicleService"));
        }

        @Override
        public void forward(Entry snapshot) {
            stub.searchVehicles(SearchVehiclesRequest.newBuilder()
                    .setFilter(SearchVehiclesRequest.Filter.newBuilder().setQuery(snapshot.currencyCode()))
                    .setOrderBy(snapshot.mandateId())
                    .build());
        }
    }

    /** Hands snapshots to acme.invoicing.v1.EInvoiceCalculationService. */
    static final class EInvoiceCalculationTarget implements Target {
        private final EInvoiceCalculationServiceGrpc.EInvoiceCalculationServiceBlockingStub stub;

        EInvoiceCalculationTarget(ChannelRegistry channels) {
            this.stub = EInvoiceCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.invoicing.v1.EInvoiceCalculationService"));
        }

        @Override
        public void forward(Entry snapshot) {
            stub.quoteEInvoice(QuoteEInvoiceRequest.newBuilder()
                    .setEInvoice(EInvoice.newBuilder().setEInvoiceId(snapshot.currencyCode()))
                    .setDetails(QuoteEInvoiceRequest.Details.newBuilder().setCurrencyCode(snapshot.mandateId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = MandateCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.banking.v1.MandateCalculationService"));
        var got = origin.calculateMandate(CalculateMandateRequest.newBuilder().setReason("live-backfill-mandate-code").build());
        Entry snapshot = new Entry(got.getBreakdown().getCurrencyCode(), got.getMandate().getMandateId());
        routeBackfillMandateCode("e-invoice-calculation", snapshot, Map.of(
                "stress-test-approval", new StressTestApprovalTarget(channels),
                "vehicle", new VehicleTarget(channels),
                "e-invoice-calculation", new EInvoiceCalculationTarget(channels)));
    }

    /** Hands a snapshot to the target registered for its kind. */
    static void routeBackfillMandateCode(String kind, Entry snapshot, Map<String, Target> registry) {
        Target target = registry.get(kind);
        if (target == null) {
            throw new IllegalStateException("nothing registered for " + kind);
        }
        target.forward(snapshot);
    }
}
