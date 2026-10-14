package com.acme.finance.ops.creditreconciler;

import com.acme.corporateevents.v1.CorporateEvent;
import com.acme.corporateevents.v1.CorporateEventServiceGrpc;
import com.acme.corporateevents.v1.UpdateCorporateEventRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.fuel.v1.FuelCardCalculationServiceGrpc;
import com.acme.fuel.v1.SimulateFuelCardRequest;
import com.acme.payroll.v1.SimulateTaxWithholdingRequest;
import com.acme.payroll.v1.TaxWithholdingCalculationServiceGrpc;
import com.acme.sponsorships.v1.CalculateSponsorRequest;
import com.acme.sponsorships.v1.SponsorCalculationServiceGrpc;

/** Reads acme.payroll.v1.TaxWithholdingCalculationService/SimulateTaxWithholding and hands what it keeps to the handoff of its kind. */
final class ExportTaxWithholdingId {
    private ExportTaxWithholdingId() {}

    /** What the job keeps of each SimulateTaxWithholding response. */
    record Row(String taxWithholdingId, String description) {}

    /** Hands each entry on, after noting it. */
    abstract static class Handoff {
        final void apply(Row entry) {
            System.out.println("handing off " + entry.taxWithholdingId());
            perform(entry);
        }

        protected abstract void perform(Row entry);
    }

    /** Passes entries to acme.corporateevents.v1.CorporateEventService. */
    static final class CorporateEventHandoff extends Handoff {
        private final CorporateEventServiceGrpc.CorporateEventServiceBlockingStub stub;

        CorporateEventHandoff(ChannelRegistry channels) {
            this.stub = CorporateEventServiceGrpc.newBlockingStub(channels.lookup("acme.corporateevents.v1.CorporateEventService"));
        }

        @Override
        protected void perform(Row entry) {
            stub.updateCorporateEvent(UpdateCorporateEventRequest.newBuilder()
                    .setCorporateEvent(CorporateEvent.newBuilder().setTitle(entry.description()))
                    .build());
        }
    }

    /** Sends entries to acme.fuel.v1.FuelCardCalculationService. */
    static final class FuelCardCalculationHandoff extends Handoff {
        private final FuelCardCalculationServiceGrpc.FuelCardCalculationServiceBlockingStub stub;

        FuelCardCalculationHandoff(ChannelRegistry channels) {
            this.stub = FuelCardCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.fuel.v1.FuelCardCalculationService"));
        }

        @Override
        protected void perform(Row entry) {
            stub.simulateFuelCard(SimulateFuelCardRequest.newBuilder().setFuelCardId(entry.description()).build());
        }
    }

    /** Passes entries to acme.sponsorships.v1.SponsorCalculationService. */
    static final class SponsorCalculationHandoff extends Handoff {
        private final SponsorCalculationServiceGrpc.SponsorCalculationServiceBlockingStub stub;

        SponsorCalculationHandoff(ChannelRegistry channels) {
            this.stub = SponsorCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.sponsorships.v1.SponsorCalculationService"));
        }

        @Override
        protected void perform(Row entry) {
            stub.calculateSponsor(CalculateSponsorRequest.newBuilder()
                    .setSponsorId(entry.taxWithholdingId())
                    .setReason(entry.description())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = TaxWithholdingCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.TaxWithholdingCalculationService"));
        var found = upstream.simulateTaxWithholding(SimulateTaxWithholdingRequest.newBuilder().setTaxWithholdingId("current-export-tax-withholding-id").build());
        Row entry = new Row(
                found.getTaxWithholding().getTaxWithholdingId(),
                found.getTaxWithholding().getDescription());
        Handoff handoff = new FuelCardCalculationHandoff(channels);
        handoff.apply(entry);
    }
}
