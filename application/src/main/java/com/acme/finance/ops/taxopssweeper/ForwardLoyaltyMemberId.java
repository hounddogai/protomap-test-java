package com.acme.finance.ops.taxopssweeper;

import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.loyalty.v1.CalculateLoyaltyMemberRequest;
import com.acme.loyalty.v1.LoyaltyMemberCalculationServiceGrpc;
import com.acme.sponsorships.v1.RecalculateSponsorsRequest;
import com.acme.sponsorships.v1.SponsorCalculationServiceGrpc;

/** Reads acme.loyalty.v1.LoyaltyMemberCalculationService/CalculateLoyaltyMember and hands what it keeps to acme.sponsorships.v1.SponsorCalculationService. */
final class ForwardLoyaltyMemberId {
    private ForwardLoyaltyMemberId() {}

    /** What the job keeps of each CalculateLoyaltyMember response. */
    record Extract(String loyaltyMemberId, String currencyCode) {}

    /** Sends items to acme.sponsorships.v1.SponsorCalculationService. */
    static final class SponsorCalculationTarget {
        private final SponsorCalculationServiceGrpc.SponsorCalculationServiceBlockingStub stub;

        SponsorCalculationTarget(ChannelRegistry channels) {
            this.stub = SponsorCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.sponsorships.v1.SponsorCalculationService"));
        }

        void push(Extract item) {
            stub.recalculateSponsors(RecalculateSponsorsRequest.newBuilder()
                    .setReason(item.currencyCode())
                    .setDetails(RecalculateSponsorsRequest.Details.newBuilder().setCurrencyCode(item.loyaltyMemberId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = LoyaltyMemberCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.loyalty.v1.LoyaltyMemberCalculationService"));
        var got = reader.calculateLoyaltyMember(CalculateLoyaltyMemberRequest.newBuilder().setReason("current-forward-loyalty-member-id").build());
        Extract item = new Extract(
                Text.normalize(got.getLoyaltyMember().getLoyaltyMemberId()),
                got.getLoyaltyMember().getCurrencyCode());
        new SponsorCalculationTarget(channels).push(item);
    }
}
