package com.acme.finance.ops.fpnareplicator;

import com.acme.billing.v1.GetPaymentTermRulesRequest;
import com.acme.billing.v1.PaymentTermValidationServiceGrpc;
import com.acme.budgeting.v1.BudgetQueryServiceGrpc;
import com.acme.budgeting.v1.CountBudgetsRequest;
import com.acme.contracts.v1.GetObligationRatesRequest;
import com.acme.contracts.v1.ObligationCalculationServiceGrpc;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.fuel.v1.EstimateFuelCardRequest;
import com.acme.fuel.v1.FuelCardCalculationServiceGrpc;

/** Reads acme.fuel.v1.FuelCardCalculationService/EstimateFuelCard and hands what it keeps to the destination of its kind. */
final class BackfillFuelCardMessage {
    private BackfillFuelCardMessage() {}

    /** What the job keeps of each EstimateFuelCard response. */
    record Fields(String message, String currencyCode, String correlationId) {}

    /** Where the job hands each snapshot. */
    interface Destination {
        void send(Fields snapshot);
    }

    /** Sends snapshots to acme.budgeting.v1.BudgetQueryService. */
    static final class BudgetQueryDestination implements Destination {
        private final BudgetQueryServiceGrpc.BudgetQueryServiceBlockingStub stub;

        BudgetQueryDestination(ChannelRegistry channels) {
            this.stub = BudgetQueryServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.BudgetQueryService"));
        }

        @Override
        public void send(Fields snapshot) {
            stub.countBudgets(CountBudgetsRequest.newBuilder()
                    .setOrderBy(snapshot.message())
                    .setFilter(CountBudgetsRequest.Filter.newBuilder().setOwnerId(snapshot.correlationId()))
                    .build());
        }
    }

    /** Writes snapshots to acme.billing.v1.PaymentTermValidationService. */
    static final class PaymentTermValidationDestination implements Destination {
        private final PaymentTermValidationServiceGrpc.PaymentTermValidationServiceBlockingStub stub;

        PaymentTermValidationDestination(ChannelRegistry channels) {
            this.stub = PaymentTermValidationServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.PaymentTermValidationService"));
        }

        @Override
        public void send(Fields snapshot) {
            stub.getPaymentTermRules(GetPaymentTermRulesRequest.newBuilder()
                    .setPaymentTermId(snapshot.currencyCode())
                    .build());
        }
    }

    /** Hands snapshots to acme.contracts.v1.ObligationCalculationService. */
    static final class ObligationCalculationDestination implements Destination {
        private final ObligationCalculationServiceGrpc.ObligationCalculationServiceBlockingStub stub;

        ObligationCalculationDestination(ChannelRegistry channels) {
            this.stub = ObligationCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.contracts.v1.ObligationCalculationService"));
        }

        @Override
        public void send(Fields snapshot) {
            stub.getObligationRates(GetObligationRatesRequest.newBuilder()
                    .setObligationId(snapshot.correlationId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = FuelCardCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.fuel.v1.FuelCardCalculationService"));
        var response = source.estimateFuelCard(EstimateFuelCardRequest.newBuilder().setFuelCardId("nightly-backfill-fuel-card-message").build());
        Fields snapshot = new Fields(
                response.getResult().getMessage(),
                response.getFuelCard().getCurrencyCode(),
                response.getResult().getCorrelationId());
        routeBackfillFuelCardMessage("obligation-calculation", snapshot, channels);
    }

    /** Hands a snapshot to the destination of its kind. */
    static void routeBackfillFuelCardMessage(String kind, Fields snapshot, ChannelRegistry channels) {
        Destination destination = switch (kind) {
            case "budget-query" -> new BudgetQueryDestination(channels);
            case "payment-term-validation" -> new PaymentTermValidationDestination(channels);
            case "obligation-calculation" -> new ObligationCalculationDestination(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        };
        destination.send(snapshot);
    }
}
