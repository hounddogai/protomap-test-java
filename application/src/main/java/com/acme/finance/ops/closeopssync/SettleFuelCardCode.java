package com.acme.finance.ops.closeopssync;

import com.acme.finance.platform.ChannelRegistry;
import com.acme.fuel.v1.CalculateFuelCardRequest;
import com.acme.fuel.v1.FuelCardCalculationServiceGrpc;
import com.acme.helpdesk.v1.CountTicketsRequest;
import com.acme.helpdesk.v1.TicketQueryServiceGrpc;

/** Reads acme.fuel.v1.FuelCardCalculationService/CalculateFuelCard and hands what it keeps to acme.helpdesk.v1.TicketQueryService. */
final class SettleFuelCardCode {
    private SettleFuelCardCode() {}

    /** What the job keeps of each CalculateFuelCard response. */
    record Snapshot(String currencyCode, String breakdownCurrencyCode, String message) {}

    /** Writes entries to acme.helpdesk.v1.TicketQueryService. */
    static final class TicketQueryDestination {
        private final TicketQueryServiceGrpc.TicketQueryServiceBlockingStub stub;

        TicketQueryDestination(ChannelRegistry channels) {
            this.stub = TicketQueryServiceGrpc.newBlockingStub(channels.lookup("acme.helpdesk.v1.TicketQueryService"));
        }

        void forward(Snapshot entry) {
            stub.countTickets(CountTicketsRequest.newBuilder()
                    .setFilter(CountTicketsRequest.Filter.newBuilder().setOwnerId(entry.message()).setQuery(entry.breakdownCurrencyCode()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = FuelCardCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.fuel.v1.FuelCardCalculationService"));
        var found = reader.calculateFuelCard(CalculateFuelCardRequest.newBuilder().setFuelCardId("live-settle-fuel-card-code").build());
        Snapshot entry = new Snapshot(
                found.getFuelCard().getCurrencyCode(),
                found.getBreakdown().getCurrencyCode(),
                found.getResult().getMessage());
        new TicketQueryDestination(channels).forward(entry);
    }
}
