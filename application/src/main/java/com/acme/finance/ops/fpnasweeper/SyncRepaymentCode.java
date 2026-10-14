package com.acme.finance.ops.fpnasweeper;

import com.acme.concessions.v1.ConcessionStandQueryServiceGrpc;
import com.acme.concessions.v1.LookupConcessionStandRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.fuel.v1.EstimateFuelCardRequest;
import com.acme.fuel.v1.FuelCardCalculationServiceGrpc;
import com.acme.lending.v1.CalculateRepaymentRequest;
import com.acme.lending.v1.RepaymentCalculationServiceGrpc;
import com.acme.telematics.v1.FindTelemetryReadingsRequest;
import com.acme.telematics.v1.TelemetryReadingQueryServiceGrpc;
import java.util.List;

/** Reads acme.lending.v1.RepaymentCalculationService/CalculateRepayment and hands what it keeps to the handoff of its kind. */
final class SyncRepaymentCode {
    private SyncRepaymentCode() {}

    /** What the job keeps of each CalculateRepayment response. */
    record Row(String currencyCode, String status) {}

    /** Where the job hands each item. */
    interface Handoff {
        void deliver(Row item);
    }

    /** Hands items to acme.concessions.v1.ConcessionStandQueryService. */
    static final class ConcessionStandQueryHandoff implements Handoff {
        private final ConcessionStandQueryServiceGrpc.ConcessionStandQueryServiceBlockingStub stub;

        ConcessionStandQueryHandoff(ChannelRegistry channels) {
            this.stub = ConcessionStandQueryServiceGrpc.newBlockingStub(channels.lookup("acme.concessions.v1.ConcessionStandQueryService"));
        }

        @Override
        public void deliver(Row item) {
            stub.lookupConcessionStand(LookupConcessionStandRequest.newBuilder()
                    .setConcessionStandId(item.status())
                    .build());
        }
    }

    /** Sends items to acme.fuel.v1.FuelCardCalculationService. */
    static final class FuelCardCalculationHandoff implements Handoff {
        private final FuelCardCalculationServiceGrpc.FuelCardCalculationServiceBlockingStub stub;

        FuelCardCalculationHandoff(ChannelRegistry channels) {
            this.stub = FuelCardCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.fuel.v1.FuelCardCalculationService"));
        }

        @Override
        public void deliver(Row item) {
            stub.estimateFuelCard(EstimateFuelCardRequest.newBuilder()
                    .setFuelCardId(item.status())
                    .setDetails(EstimateFuelCardRequest.Details.newBuilder().setCurrencyCode(item.currencyCode()))
                    .build());
        }
    }

    /** Writes items to acme.telematics.v1.TelemetryReadingQueryService. */
    static final class TelemetryReadingQueryHandoff implements Handoff {
        private final TelemetryReadingQueryServiceGrpc.TelemetryReadingQueryServiceBlockingStub stub;

        TelemetryReadingQueryHandoff(ChannelRegistry channels) {
            this.stub = TelemetryReadingQueryServiceGrpc.newBlockingStub(channels.lookup("acme.telematics.v1.TelemetryReadingQueryService"));
        }

        @Override
        public void deliver(Row item) {
            stub.findTelemetryReadings(FindTelemetryReadingsRequest.newBuilder()
                    .setFilter(FindTelemetryReadingsRequest.Filter.newBuilder().setQuery(item.currencyCode()).setOwnerId(item.status()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = RepaymentCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.lending.v1.RepaymentCalculationService"));
        var response = source.calculateRepayment(CalculateRepaymentRequest.newBuilder().setReason("nightly-sync-repayment-code").build());
        Row item = new Row(
                response.getBreakdown().getCurrencyCode(),
                Text.normalize(response.getResult().getStatus()));
        List<Handoff> chain = List.of(
                new ConcessionStandQueryHandoff(channels),
                new FuelCardCalculationHandoff(channels),
                new TelemetryReadingQueryHandoff(channels));
        chain.get(2).deliver(item);
    }
}
