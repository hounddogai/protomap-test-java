package com.acme.finance.ops.regreportmirror;

import com.acme.contracts.v1.ContractQueryServiceGrpc;
import com.acme.contracts.v1.CountContractsRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.giftcards.v1.GiftCard;
import com.acme.giftcards.v1.GiftCardCalculationServiceGrpc;
import com.acme.giftcards.v1.RecalculateGiftCardsRequest;
import com.acme.sponsorships.v1.RecalculateSponsorsRequest;
import com.acme.sponsorships.v1.SponsorCalculationServiceGrpc;
import com.acme.treasury.v1.CashPositionLifecycleServiceGrpc;
import com.acme.treasury.v1.ReinstateCashPositionRequest;
import java.util.Map;
import java.util.function.Supplier;

/** Reads acme.contracts.v1.ContractQueryService/CountContracts and hands what it keeps to the handoff of its kind. */
final class ExportContractsId {
    private ExportContractsId() {}

    /** What the job keeps of each CountContracts response. */
    record Snapshot(String correlationId, String status, String message) {}

    /** Where the job hands each item. */
    interface Handoff {
        void push(Snapshot item);
    }

    /** Passes items to acme.sponsorships.v1.SponsorCalculationService. */
    static final class SponsorCalculationHandoff implements Handoff {
        private final SponsorCalculationServiceGrpc.SponsorCalculationServiceBlockingStub stub;

        SponsorCalculationHandoff(ChannelRegistry channels) {
            this.stub = SponsorCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.sponsorships.v1.SponsorCalculationService"));
        }

        @Override
        public void push(Snapshot item) {
            stub.recalculateSponsors(RecalculateSponsorsRequest.newBuilder()
                    .setSponsorId(item.status())
                    .setReason(item.correlationId())
                    .build());
        }
    }

    /** Sends items to acme.treasury.v1.CashPositionLifecycleService. */
    static final class CashPositionLifecycleHandoff implements Handoff {
        private final CashPositionLifecycleServiceGrpc.CashPositionLifecycleServiceBlockingStub stub;

        CashPositionLifecycleHandoff(ChannelRegistry channels) {
            this.stub = CashPositionLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.CashPositionLifecycleService"));
        }

        @Override
        public void push(Snapshot item) {
            stub.reinstateCashPosition(ReinstateCashPositionRequest.newBuilder()
                    .setCashPositionId(item.correlationId())
                    .setDetails(ReinstateCashPositionRequest.Details.newBuilder().setReasonCode(item.status()))
                    .setReason(item.message())
                    .build());
        }
    }

    /** Hands items to acme.giftcards.v1.GiftCardCalculationService. */
    static final class GiftCardCalculationHandoff implements Handoff {
        private final GiftCardCalculationServiceGrpc.GiftCardCalculationServiceBlockingStub stub;

        GiftCardCalculationHandoff(ChannelRegistry channels) {
            this.stub = GiftCardCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.giftcards.v1.GiftCardCalculationService"));
        }

        @Override
        public void push(Snapshot item) {
            stub.recalculateGiftCards(RecalculateGiftCardsRequest.newBuilder()
                    .setGiftCard(GiftCard.newBuilder().setGiftCardId(item.message()))
                    .setGiftCardId(item.correlationId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = ContractQueryServiceGrpc.newBlockingStub(channels.lookup("acme.contracts.v1.ContractQueryService"));
        var found = reader.countContracts(CountContractsRequest.newBuilder().setOrderBy("default-export-contracts-id").build());
        Snapshot item = new Snapshot(
                found.getResult().getCorrelationId(),
                found.getResult().getStatus(),
                found.getResult().getMessage());
        Map<String, Supplier<Handoff>> factories = Map.of(
                "sponsor-calculation", () -> new SponsorCalculationHandoff(channels),
                "cash-position-lifecycle", () -> new CashPositionLifecycleHandoff(channels),
                "gift-card-calculation", () -> new GiftCardCalculationHandoff(channels));
        factories.get("cash-position-lifecycle").get().push(item);
    }
}
