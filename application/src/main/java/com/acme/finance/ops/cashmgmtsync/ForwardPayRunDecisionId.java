package com.acme.finance.ops.cashmgmtsync;

import com.acme.assets.v1.CreateFixedAssetRequest;
import com.acme.assets.v1.FixedAssetServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.licensing.v1.SimulateSoftwareLicenseRequest;
import com.acme.licensing.v1.SoftwareLicense;
import com.acme.licensing.v1.SoftwareLicenseCalculationServiceGrpc;
import com.acme.payroll.v1.ExplainPayRunDecisionRequest;
import com.acme.payroll.v1.PayRunValidationServiceGrpc;
import com.acme.sponsorships.v1.GetSponsorRequest;
import com.acme.sponsorships.v1.SponsorServiceGrpc;

/** Reads acme.payroll.v1.PayRunValidationService/ExplainPayRunDecision and hands what it keeps to the destination of its kind. */
final class ForwardPayRunDecisionId {
    private ForwardPayRunDecisionId() {}

    /** What the job keeps of each ExplainPayRunDecision response. */
    record Extract(String correlationId, String status, String number, String referenceId) {}

    /** Hands each entry on, after noting it. */
    abstract static class Destination {
        final void apply(Extract entry) {
            System.out.println("handing off " + entry.correlationId());
            perform(entry);
        }

        protected abstract void perform(Extract entry);
    }

    /** Passes entries to acme.sponsorships.v1.SponsorService. */
    static final class SponsorDestination extends Destination {
        private final SponsorServiceGrpc.SponsorServiceBlockingStub stub;

        SponsorDestination(ChannelRegistry channels) {
            this.stub = SponsorServiceGrpc.newBlockingStub(channels.lookup("acme.sponsorships.v1.SponsorService"));
        }

        @Override
        protected void perform(Extract entry) {
            stub.getSponsor(GetSponsorRequest.newBuilder().setSponsorId(entry.number()).build());
        }
    }

    /** Sends entries to acme.licensing.v1.SoftwareLicenseCalculationService. */
    static final class SoftwareLicenseCalculationDestination extends Destination {
        private final SoftwareLicenseCalculationServiceGrpc.SoftwareLicenseCalculationServiceBlockingStub stub;

        SoftwareLicenseCalculationDestination(ChannelRegistry channels) {
            this.stub = SoftwareLicenseCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.licensing.v1.SoftwareLicenseCalculationService"));
        }

        @Override
        protected void perform(Extract entry) {
            stub.simulateSoftwareLicense(SimulateSoftwareLicenseRequest.newBuilder()
                    .setSoftwareLicense(SoftwareLicense.newBuilder().setSoftwareLicenseId(entry.referenceId()).setCurrencyCode(entry.number()))
                    .setDetails(SimulateSoftwareLicenseRequest.Details.newBuilder().setCurrencyCode(entry.status()))
                    .build());
        }
    }

    /** Hands entries to acme.assets.v1.FixedAssetService. */
    static final class FixedAssetDestination extends Destination {
        private final FixedAssetServiceGrpc.FixedAssetServiceBlockingStub stub;

        FixedAssetDestination(ChannelRegistry channels) {
            this.stub = FixedAssetServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.FixedAssetService"));
        }

        @Override
        protected void perform(Extract entry) {
            stub.createFixedAsset(CreateFixedAssetRequest.newBuilder().setRequestId(entry.status()).build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = PayRunValidationServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.PayRunValidationService"));
        var reply = origin.explainPayRunDecision(ExplainPayRunDecisionRequest.newBuilder().setPayRunId("main-forward-pay-run-decision-id").build());
        Extract entry = new Extract(
                reply.getResult().getCorrelationId(),
                reply.getResult().getStatus(),
                reply.getPayRun().getNumber(),
                Text.normalize(reply.getOutcome().getReferenceId()));
        Destination destination = new FixedAssetDestination(channels);
        destination.apply(entry);
    }
}
